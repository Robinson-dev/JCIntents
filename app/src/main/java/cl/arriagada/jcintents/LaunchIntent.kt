package cl.arriagada.jcintents

import android.content.Context
import android.content.Intent
import android.media.audiofx.BassBoost
import android.provider.AlarmClock
import android.provider.CalendarContract
import android.provider.ContactsContract
import android.provider.MediaStore
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.compose.ui.text.font.FontVariation

class LaunchIntent (private  val context: Context){
    fun shareText(){
        Log.i("text","Curso de kotlin, Udemy")
        val intent = Intent()
        intent.apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "Curso de Android")
        }
        startIntent(intent)
    }

    fun setAlarm(){
        Log.i("text","setAlarm")
        val intent = Intent(AlarmClock.ACTION_SET_ALARM)
        intent.apply {
            putExtra(AlarmClock.EXTRA_MESSAGE, "Curso de Android, UDEMY¡¡")
            putExtra(AlarmClock.EXTRA_HOUR, 5)
            putExtra(AlarmClock.EXTRA_MINUTES,52)
        }
        startIntent(intent)
    }
    fun setCalendar(){
        Log.i("text","setCalendar")
        val intent= Intent(Intent.ACTION_INSERT)
        intent.apply {
            data = CalendarContract.Events.CONTENT_URI
            putExtra(CalendarContract.Events.TITLE, "Curso de Android, UDEMY¡¡")
            putExtra(CalendarContract.Events.DESCRIPTION, "Cumpleaños ¡¡")
            putExtra(CalendarContract.Events.EVENT_LOCATION,"Santiago")
            putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME,1774861482000)
            putExtra(CalendarContract.EXTRA_EVENT_END_TIME,1774170282000)
        }
        startIntent(intent)
    }
    fun openCamera(){
        Log.i("text","openCamera")
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startIntent(intent)
    }

    fun openFiles() {
        Log.i( "CursosANTAG",  "openFiles")
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
        intent.apply {
            type = "image/*"
            addCategory(Intent.CATEGORY_OPENABLE)
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE,  false)
        }
        (context as? MainActivity)?.galleryResult?.launch(intent)
    }
    fun openSettings(){
        Log.i("text","openSettings")
        val intent= Intent(Settings.ACTION_SETTINGS)
        startIntent(intent)
    }
    fun addContact() {
        val intent = Intent(ContactsContract.Intents.Insert.ACTION).apply {
            type = ContactsContract.RawContacts.CONTENT_TYPE
        }
        startIntent(intent)
    }
    fun dialPhone(){
        Log.i("text","dialPhone")
    }
    fun sendEmail(){
        Log.i("text","sendEmail")
    }
    fun sendSMS(){
        Log.i("text","sendSMS")
    }

    fun showMap(){
        Log.i("text","showMap")
    }
    fun searchMusic(){
        Log.i("text","searchMusic")
    }
    fun search(){
        Log.i("text","search")
    }
    fun openWeb(){
        Log.i("text","openWeb")
    }

    private fun startIntent(intent: Intent){
        val chooser: Intent = Intent.createChooser(intent, "JC Intents")
        if (intent.resolveActivity(context.packageManager)!=null){
            context.startActivity(chooser)
        }else{
            Toast.makeText(context,"no hay apps disponibles", Toast.LENGTH_SHORT).show()
        }

    }

}