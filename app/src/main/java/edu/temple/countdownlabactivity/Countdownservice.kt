package edu.temple.countdownlabactivity

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class Countdownservice : Service() {



    companion object{
        val tag = "Countdownservice"
        val EXTRA_SECONDS = "extra_seconds"
    }

    private val serviceJob = SupervisorJob()
    private val serviceScope = CoroutineScope(Dispatchers.Default + serviceJob)
    private var currentCountdown: Job? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val sec = intent?.getIntExtra(EXTRA_SECONDS, 0) ?:0
        if (sec <= 0){
            stopSelfResult(startId)
            return START_NOT_STICKY
        }

        currentCountdown?.cancel()
        currentCountdown = serviceScope.launch {
            try{
                for (t in sec downTo 0){
                    Log.i(tag,"Countdown $t")
                    delay(1000L)
                }
                Log.i(tag,"complete")
            }catch (_: CancellationException){
                Log.i(tag,"cancelled")
            }finally {
                stopSelf(startId)
            }
        }
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent): IBinder? = null


    override fun onDestroy() {
        currentCountdown?.cancel()
        serviceJob.cancel()
        Log.i(tag,"stopped")
        super.onDestroy()
    }
}