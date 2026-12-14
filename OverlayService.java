package com.resonance.eggcounter;
import android.app.Service; import android.content.Intent; import android.graphics.PixelFormat; import android.os.*; import android.view.*; import android.widget.*;
public class OverlayService extends Service {
 WindowManager wm; View panel; WindowManager.LayoutParams lp; android.content.SharedPreferences pref; int count,shiny; TextView cv,sv; float dx,dy; int sx,sy;
 int d(int x){return (int)(x*getResources().getDisplayMetrics().density+.5f);}
 TextView txt(String s,int z){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(-1);return t;}
 Button btn(String s){Button b=new Button(this);b.setText(s);b.setTextSize(12);return b;}
 void save(){pref.edit().putInt("count",count).putInt("shiny",shiny).apply();cv.setText("🥚 "+count+"회");sv.setText("✨ 이로치 "+shiny+"마리");}
 public void onCreate(){super.onCreate();pref=getSharedPreferences("counter",0);count=pref.getInt("count",0);shiny=pref.getInt("shiny",0);wm=(WindowManager)getSystemService(WINDOW_SERVICE);
 LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(d(8),d(6),d(8),d(6));root.setBackgroundColor(0xee252b46);
 TextView head=txt("Resonance · 잡고 이동",13);root.addView(head);
 head.setOnTouchListener((v,e)->{if(e.getAction()==0){dx=e.getRawX();dy=e.getRawY();sx=lp.x;sy=lp.y;return true;}if(e.getAction()==2){lp.x=sx+(int)(e.getRawX()-dx);lp.y=sy+(int)(e.getRawY()-dy);wm.updateViewLayout(panel,lp);return true;}return true;});
 cv=txt("",22);root.addView(cv);sv=txt("",13);root.addView(sv);
 LinearLayout r=new LinearLayout(this);Button p=btn("+1"),m=btn("-1");r.addView(p,new LinearLayout.LayoutParams(0,d(44),1));r.addView(m,new LinearLayout.LayoutParams(0,d(44),1));root.addView(r);
 LinearLayout r2=new LinearLayout(this);Button sh=btn("이로치 +1"),cl=btn("닫기");r2.addView(sh,new LinearLayout.LayoutParams(0,d(44),1));r2.addView(cl,new LinearLayout.LayoutParams(0,d(44),1));root.addView(r2);
 p.setOnClickListener(v->{count++;save();});m.setOnClickListener(v->{count=Math.max(0,count-1);save();});sh.setOnClickListener(v->{count++;shiny++;save();});cl.setOnClickListener(v->stopSelf());
 panel=root;int type=Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE;
 lp=new WindowManager.LayoutParams(d(190),-2,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);lp.gravity=Gravity.TOP|Gravity.START;lp.x=d(12);lp.y=d(110);wm.addView(panel,lp);save();
 }
 public int onStartCommand(Intent i,int f,int id){return START_STICKY;} public void onDestroy(){if(panel!=null)wm.removeView(panel);super.onDestroy();} public IBinder onBind(Intent i){return null;}
}