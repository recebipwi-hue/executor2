package com.neonx.executor.svc;
import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.neonx.executor.MainActivity;
import com.neonx.executor.R;
public class OverlayService extends Service {
    private WindowManager wm;private ImageView bubble;private WindowManager.LayoutParams lp;
    @Override public void onCreate(){
        super.onCreate();wm=(WindowManager)getSystemService(WINDOW_SERVICE);
        bubble=new ImageView(this);bubble.setImageResource(R.drawable.ic_bubble);
        int type=android.os.Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE;
        lp=new WindowManager.LayoutParams(130,130,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);
        lp.gravity=Gravity.TOP|Gravity.START;lp.x=20;lp.y=260;
        bubble.setOnTouchListener(new View.OnTouchListener(){
            int ix,iy;float tx,ty;
            @Override public boolean onTouch(View v,MotionEvent e){
                switch(e.getAction()){
                    case MotionEvent.ACTION_DOWN:ix=lp.x;iy=lp.y;tx=e.getRawX();ty=e.getRawY();return false;
                    case MotionEvent.ACTION_MOVE:lp.x=ix+(int)(e.getRawX()-tx);lp.y=iy+(int)(e.getRawY()-ty);wm.updateViewLayout(bubble,lp);return false;
                    case MotionEvent.ACTION_UP:
                        if(Math.abs(e.getRawX()-tx)<12&&Math.abs(e.getRawY()-ty)<12)
                            startActivity(new Intent(OverlayService.this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                        return false;}
                return false;}});
        try{wm.addView(bubble,lp);}catch(Exception ignored){}
    }
    @Override public void onDestroy(){try{if(bubble!=null)wm.removeView(bubble);}catch(Exception ignored){}super.onDestroy();}
    @Override public IBinder onBind(Intent i){return null;}
}
