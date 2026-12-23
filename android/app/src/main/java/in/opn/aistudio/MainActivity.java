package in.opn.aistudio;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.content.Intent;
import android.speech.RecognizerIntent;
import java.util.Locale;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    int navy=Color.rgb(20,28,58), gold=Color.rgb(230,177,65), cream=Color.rgb(250,247,239);
    LinearLayout root;
    EditText topic;
    TextView output;
    static final int VOICE_REQUEST=701;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        showHome();
    }
    void base() {
        ScrollView scroll=new ScrollView(this);
        root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20,22,20,28); root.setBackgroundColor(cream);
        scroll.addView(root); setContentView(scroll); header();
    }
    void showHome() {
        base();
        section("OPN AI दुनिया — आपका क्रिएटर स्टूडियो");
        addText("OPN Bhakti Music के लिए स्क्रिप्ट, भजन, पोस्टर और वीडियो की तैयारी एक जगह करें।",15,Color.DKGRAY);
        section("आपका AI एजेंट");
        addTool("🎤 बोलकर काम करवाएँ","हिंदी में बोलें; आपकी बात ChatGPT को भेजने के लिए खुलेगी।",()->startVoiceAgent());
        section("बनाएँ");
        addTool("✍️ हिंदी स्क्रिप्ट मेकर","रामायण, हनुमान जी और भक्ति विषयों पर स्क्रिप्ट का ड्राफ्ट",()->showBuilder("script"));
        addTool("🎵 भजन / रैप गीत आइडिया","भजन के बोल और म्यूजिक जनरेशन के लिए प्रॉम्प्ट तैयार करें",()->showBuilder("music"));
        addTool("🖼️ पोस्टर और थंबनेल प्रॉम्प्ट","YouTube थंबनेल और भक्ति पोस्टर का विवरण बनाएँ",()->showBuilder("image"));
        addTool("🎙️ हिंदी AI आवाज़","तैयार टेक्स्ट को आवाज़ में बदलने के लिए ElevenLabs खोलें",()->open("https://elevenlabs.io/"));
        addTool("🎬 वीडियो एडिटर","वीडियो काटने, जोड़ने और एडिट करने के लिए CapCut खोलें",()->open("https://www.capcut.com/"));
        section("चैनल और योजना");
        addTool("📺 OPN Bhakti Music","अपना YouTube चैनल खोलें",()->open("https://www.youtube.com/@OPNbhaktimusic"));
        addTool("📅 साप्ताहिक प्लानर","7 दिन की भक्ति वीडियो योजना देखें",()->showPlanner());
        section("कैसे काम करता है?");
        addText("स्क्रिप्ट, गीत और पोस्टर वाले टूल आपके लिए कॉपी करने योग्य ड्राफ्ट/प्रॉम्प्ट बनाते हैं। आवाज़ और वीडियो एडिटिंग बाहरी सेवाओं में खुलती है। इस संस्करण में ऐप के अंदर ऑटोमैटिक AI जनरेशन या YouTube पर ऑटो-अपलोड चालू नहीं है। कुछ सेवाओं के लिए इंटरनेट, लॉगिन या भुगतान की जरूरत हो सकती है।",13,Color.DKGRAY);
        TextView ver=addText("OPN AI दुनिया • संस्करण 4.0",12,Color.GRAY); ver.setGravity(Gravity.CENTER); ver.setPadding(0,24,0,0);
    }
    void startVoiceAgent(){
        try { Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH); i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM); i.putExtra(RecognizerIntent.EXTRA_LANGUAGE,"hi-IN"); i.putExtra(RecognizerIntent.EXTRA_PROMPT,"OPN AI एजेंट को अपना काम बताइए"); startActivityForResult(i,VOICE_REQUEST); }
        catch(Exception e){ Toast.makeText(this,"इस मोबाइल में हिंदी वॉइस इनपुट उपलब्ध नहीं है।",Toast.LENGTH_LONG).show(); }
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){ super.onActivityResult(requestCode,resultCode,data); if(requestCode==VOICE_REQUEST && resultCode==RESULT_OK && data!=null){ java.util.ArrayList<String> r=data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS); if(r!=null && !r.isEmpty()){ String command=r.get(0); Intent send=new Intent(Intent.ACTION_SEND); send.setType("text/plain"); send.putExtra(Intent.EXTRA_TEXT,"आप OPN AI Agent हैं। इस काम को हिंदी में पूरा करने में मेरी मदद करें: "+command); send.setPackage("com.openai.chatgpt"); try{startActivity(send);}catch(Exception e){send.setPackage(null);startActivity(Intent.createChooser(send,"AI एजेंट चुनें"));} } } }
    void header() {
        LinearLayout h=new LinearLayout(this); h.setOrientation(LinearLayout.VERTICAL); h.setPadding(12,12,12,18); h.setBackground(round(navy,18));
        try { java.io.InputStream in=getAssets().open("brand_header.b64"); java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream(); byte[] buf=new byte[4096]; int n; while((n=in.read(buf))>0) out.write(buf,0,n); in.close(); byte[] raw=Base64.decode(out.toString("UTF-8"),Base64.DEFAULT); Bitmap photo=BitmapFactory.decodeByteArray(raw,0,raw.length); if(photo!=null){ ImageView hero=new ImageView(this); hero.setImageBitmap(photo); hero.setScaleType(ImageView.ScaleType.CENTER_CROP); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,520); hp.bottomMargin=12; h.addView(hero,hp); } } catch(Exception ignored) {}
        TextView brand=addText("OPN",16,gold); brand.setTypeface(null,Typeface.BOLD);
        TextView title=addText("AI दुनिया",24,Color.WHITE); title.setTypeface(null,Typeface.BOLD);
        h.addView(brand); h.addView(title); h.addView(addText("आपका अपना डिजिटल क्रिएटर साथी",14,Color.WHITE)); root.addView(h);
    }
    void section(String s){TextView t=addText(s,19,navy);t.setTypeface(null,Typeface.BOLD);t.setPadding(2,22,2,10);}
    TextView addText(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
    GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    void addTool(String name,String desc,Runnable action){
        LinearLayout c=new LinearLayout(this);c.setOrientation(LinearLayout.VERTICAL);c.setPadding(16,14,16,14);c.setBackground(round(Color.WHITE,16));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,0,0,10);root.addView(c,p);
        TextView n=addText(name,17,navy);n.setTypeface(null,Typeface.BOLD);c.addView(n);
        TextView d=addText(desc,13,Color.DKGRAY);d.setPadding(0,5,0,8);c.addView(d);
        Button b=new Button(this);b.setText("खोलें");b.setTextColor(Color.WHITE);b.setBackground(round(navy,12));c.addView(b);b.setOnClickListener(v->action.run());
    }
    void showBuilder(String kind) {
        base();
        String heading=kind.equals("script")?"हिंदी स्क्रिप्ट मेकर":kind.equals("music")?"भजन / रैप गीत आइडिया":"पोस्टर और थंबनेल प्रॉम्प्ट";
        section(heading);
        topic=new EditText(this);topic.setSingleLine(false);topic.setMinLines(2);topic.setHint("विषय लिखें, जैसे हनुमान जी की महिमा");topic.setTextSize(16);root.addView(topic);
        Button make=new Button(this);make.setText("तैयार करें");root.addView(make);
        output=addText("",15,Color.DKGRAY);output.setPadding(0,18,0,18);root.addView(output);
        make.setOnClickListener(v->{
            String s=topic.getText().toString().trim();if(s.isEmpty())s="हनुमान जी की महिमा";
            String result;
            if(kind.equals("script")) result="शीर्षक: "+s+" | OPN Bhakti Music\n\nनमस्कार भक्तों! आज हम जानेंगे "+s+" के बारे में। प्रभु श्रीराम और हनुमान जी का स्मरण करें।\n\nमुख्य भाग: इस विषय की कथा सरल, भावपूर्ण और श्रद्धापूर्ण भाषा में सुनाएँ।\n\nसमापन: जय श्रीराम! जय बजरंगबली! वीडियो पसंद आए तो OPN Bhakti Music को सब्सक्राइब करें।\n\nयह संपादन योग्य शुरुआती ड्राफ्ट है।";
            else if(kind.equals("music")) result="MUSIC GENERATION PROMPT\nविषय: "+s+"\nभाषा: हिंदी\nशैली: मधुर, गंभीर पुरुष स्वर वाला भक्तिमय गीत।\nवाद्य: हारमोनियम, तबला, बांसुरी और हल्का ढोलक।\nभाव: श्रद्धा, ऊर्जा और सकारात्मकता।\nचैनल: OPN Bhakti Music\n\nइसे किसी AI music सेवा में प्रॉम्प्ट के रूप में इस्तेमाल करें।";
            else result="IMAGE GENERATION PROMPT\nविषय: "+s+"\nभक्ति-भाव से भरपूर सिनेमैटिक भारतीय पौराणिक दृश्य, सुंदर प्रकाश, साफ और आकर्षक रचना, हाई डिटेल, बिना गलत लिखावट के। YouTube थंबनेल के लिए 16:9 अनुपात, टेक्स्ट के लिए खाली जगह और OPN Bhakti Music की भावना।\n\nइस प्रॉम्प्ट को इमेज जनरेटर में इस्तेमाल करें।";
            output.setText(result);
            Button copy=new Button(this);copy.setText("कॉपी करें");root.addView(copy,root.indexOfChild(output)+1);
            copy.setOnClickListener(x->{ClipboardManager cm=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);cm.setPrimaryClip(ClipData.newPlainText("OPN draft",result));Toast.makeText(this,"कॉपी हो गया",Toast.LENGTH_SHORT).show();});
            Button share=new Button(this);share.setText("शेयर करें");root.addView(share,root.indexOfChild(output)+2);
            share.setOnClickListener(x->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,result);startActivity(Intent.createChooser(i,"शेयर करें"));});
        });
        Button back=new Button(this);back.setText("मुख्य पेज पर लौटें");root.addView(back);back.setOnClickListener(v->showHome());
    }
    void showPlanner(){
        base();section("साप्ताहिक भक्ति वीडियो योजना");
        String[] days={"सोमवार — हनुमान जी का 1 मिनट संदेश","मंगलवार — सुंदरकांड की चौपाई","बुधवार — रामायण का प्रसंग","गुरुवार — श्रीराम भजन","शुक्रवार — हनुमान चालीसा की पंक्ति","शनिवार — बजरंगबली की महिमा","रविवार — सप्ताह का लंबा भक्ति वीडियो"};
        for(String day:days){TextView t=addText("• "+day,16,navy);t.setPadding(4,10,4,10);root.addView(t);}
        Button back=new Button(this);back.setText("मुख्य पेज पर लौटें");root.addView(back);back.setOnClickListener(v->showHome());
    }
    void open(String url){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(Exception e){Toast.makeText(this,"लिंक नहीं खुल सका",Toast.LENGTH_SHORT).show();}}
}
