package com.resonance.eggcounter;
import android.app.Activity; import android.content.Intent; import android.net.Uri; import android.os.Bundle; import android.provider.Settings; import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(32,40,32,20); l.setBackgroundColor(0xff171a2b);
 TextView t=new TextView(this); t.setText("🥚 Resonance Egg Counter\n\n게임 위에 작은 카운터 창을 띄웁니다.\n기록은 자동 저장됩니다."); t.setTextSize(20); t.setTextColor(-1); l.addView(t);
 Button a=new Button(this); a.setText("플로팅 창 실행"); l.addView(a); setContentView(l);
 a.setOnClickListener(v->{if(!Settings.canDrawOverlays(this)){startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName())));}else{startService(new Intent(this,OverlayService.class));finish();}});
 }
}