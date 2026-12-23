package in.opn.aistudio;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int navy = Color.rgb(20, 28, 58), gold = Color.rgb(230, 177, 65), cream = Color.rgb(250, 247, 239);
    LinearLayout root;
    EditText topic;
    TextView output;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 22, 20, 28); root.setBackgroundColor(cream);
        scroll.addView(root); setContentView(scroll);
        header();
        section("आपका AI क्रिएटर स्टूडियो");
        TextView intro = text("भक्ति वीडियो, भजन, पोस्टर और YouTube सामग्री बनाने का शुरुआती स्टूडियो।", 15, Color.DKGRAY);
        root.addView(intro);
        section("क्रिएटर टूल्स");
        addTool("✍️  स्क्रिप्ट और चौपाई", "विषय लिखें और हिंदी वीडियो स्क्रिप्ट का प्रारूप बनाएँ", () -> showWriter());
        addTool("🎵  भजन और गीत", "भजन / हनुमान रैप के लिए गीत का आइडिया तैयार करें", () -> { topic.setText("हनुमान जी की भक्ति"); showWriter(); });
        addTool("🖼️  पोस्टर और थंबनेल", "पोस्टर बनाने के लिए इमेज टूल खोलें", () -> open("https://chatgpt.com/"));
        addTool("🎬  वीडियो एडिटर", "वीडियो एडिटिंग के लिए ऑनलाइन एडिटर खोलें", () -> open("https://www.capcut.com/"));
        addTool("🎙️  हिंदी AI आवाज़", "हिंदी टेक्स्ट-टू-स्पीच टूल खोलें", () -> open("https://elevenlabs.io/"));
        addTool("📺  YouTube चैनल", "OPN Bhakti Music चैनल खोलें", () -> open("https://www.youtube.com/@OPNbhaktimusic"));
        addTool("📅  वीडियो प्लानर", "साप्ताहिक भक्ति कंटेंट योजना देखें", () -> showPlanner());
        section("ज़रूरी जानकारी");
        TextView note = text("यह पहला बेसिक संस्करण है। असली AI गीत/आवाज़/वीडियो जनरेशन और YouTube अकाउंट कनेक्शन के लिए संबंधित सेवाओं की API अनुमति और कभी-कभी API key की जरूरत होगी। अभी ये सुविधाएँ पूरी तरह ऐप के अंदर सक्रिय नहीं हैं।", 13, Color.DKGRAY);
        note.setPadding(14,14,14,14); note.setBackground(round(Color.WHITE,14)); root.addView(note);
        TextView version = text("OPN ALL-IN-ONE AI STUDIO • संस्करण 1.0", 12, Color.GRAY);
        version.setGravity(Gravity.CENTER); version.setPadding(0,24,0,0); root.addView(version);
    }
    void header() {
        TextView brand = text("OPN", 16, gold); brand.setTypeface(null, Typeface.BOLD);
        TextView title = text("ALL-IN-ONE AI STUDIO", 25, Color.WHITE); title.setTypeface(null, Typeface.BOLD);
        LinearLayout h = new LinearLayout(this); h.setOrientation(LinearLayout.VERTICAL); h.setPadding(20,22,20,22);
        h.setBackground(round(navy,18)); h.addView(brand); h.addView(title);
        TextView sub = text("आपका अपना डिजिटल क्रिएटर साथी", 14, Color.WHITE); h.addView(sub);
        root.addView(h);
    }
    void section(String s) { TextView t=text(s,19,navy); t.setTypeface(null,Typeface.BOLD); t.setPadding(2,22,2,10); root.addView(t); }
    TextView text(String s,int size,int color) { TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); return t; }
    GradientDrawable round(int color,int radius) { GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d; }
    void addTool(String name,String desc,Runnable action) {
        LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(16,14,16,14);
        card.setBackground(round(Color.WHITE,16)); LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.setMargins(0,0,0,10); root.addView(card,cp);
        TextView n=text(name,17,navy); n.setTypeface(null,Typeface.BOLD); card.addView(n);
        TextView d=text(desc,13,Color.DKGRAY); d.setPadding(0,5,0,10); card.addView(d);
        Button btn=new Button(this); btn.setText("खोलें"); btn.setTextColor(Color.WHITE); btn.setBackground(round(navy,12)); card.addView(btn);
        btn.setOnClickListener(v -> action.run());
    }
    void showWriter() {
        root.removeAllViews(); header(); section("हिंदी स्क्रिप्ट सहायक");
        topic=new EditText(this); topic.setHint("विषय लिखें, जैसे हनुमान जी की महिमा"); topic.setTextSize(16); root.addView(topic);
        Button go=new Button(this); go.setText("स्क्रिप्ट बनाएँ"); root.addView(go);
        output=text("",15,Color.DKGRAY); output.setPadding(0,18,0,18); root.addView(output);
        go.setOnClickListener(v -> {
            String s=topic.getText().toString().trim(); if(s.isEmpty()) s="हनुमान जी की भक्ति";
            output.setText("शीर्षक: "+s+" | OPN Bhakti Music\n\nनमस्कार भक्तों! आज हम सुनेंगे "+s+" की पावन कथा। प्रभु श्रीराम और हनुमान जी का स्मरण करें।\n\nजय श्रीराम! जय बजरंगबली!\n\nसमापन: वीडियो पसंद आए तो चैनल को सब्सक्राइब करें और जय श्रीराम लिखें।\n\nनोट: यह शुरुआती नमूना स्क्रिप्ट है, AI से तैयार वास्तविक सामग्री नहीं।");
        });
        Button back=new Button(this); back.setText("मुख्य पेज पर लौटें"); root.addView(back); back.setOnClickListener(v -> recreate());
    }
    void showPlanner() {
        root.removeAllViews(); header(); section("साप्ताहिक भक्ति वीडियो योजना");
        String[] days={"सोमवार — हनुमान जी का 1 मिनट संदेश","मंगलवार — सुंदरकांड की चौपाई","बुधवार — रामायण प्रसंग","गुरुवार — श्रीराम भजन","शुक्रवार — हनुमान चालीसा की पंक्ति","शनिवार — बजरंगबली की महिमा","रविवार — सप्ताह का लंबा भक्ति वीडियो"};
        for(String day:days){ TextView t=text("• "+day,16,navy); t.setPadding(4,10,4,10); root.addView(t); }
        Button back=new Button(this); back.setText("मुख्य पेज पर लौटें"); root.addView(back); back.setOnClickListener(v -> recreate());
    }
    void open(String url) { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch(Exception e) { Toast.makeText(this,"लिंक नहीं खुल सका",Toast.LENGTH_SHORT).show(); } }
}
