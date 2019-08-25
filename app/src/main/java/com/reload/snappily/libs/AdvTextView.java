package com.reload.snappily.libs;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import com.reload.snappily.R;

import java.nio.charset.Charset;
import java.util.ArrayList;

public class AdvTextView extends androidx.emoji.widget.EmojiTextView {
    private Context mContext;
    private String mEmailColorCode;
    private String mUrlColorCode;
    private String mPhoneNumberColorCode;
    private String mMentionColorCode;
    private String mHashTagColorCode;
    private SmartTextCallback mSmartTextCallback;
    private boolean detectMentions = false;
    private boolean detectHashTags = false;

    ArrayList<Character.UnicodeBlock> english = new ArrayList<>();

    public AdvTextView(Context context) {
        super(context);
        this.mContext = context;
        init(context, null);
    }

    public AdvTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
        this.mEmailColorCode = "#3344ff";
        this.mUrlColorCode = "#8f5bff";
        this.mPhoneNumberColorCode = "#3344ff";
        this.mMentionColorCode = "#1102ff";
        this.mHashTagColorCode = "#5000ff";
        init(context, attrs);
    }

    public AdvTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    @SuppressLint("NewApi")
    public AdvTextView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        english.clear();
        english.add(Character.UnicodeBlock.BASIC_LATIN);
        english.add(Character.UnicodeBlock.LATIN_1_SUPPLEMENT);
        english.add(Character.UnicodeBlock.LATIN_EXTENDED_A);
        english.add(Character.UnicodeBlock.GENERAL_PUNCTUATION);

//        TypedArray attributes = mContext.obtainStyledAttributes(attrs, R.styleable.AdvTextView, 0, 0);

        @SuppressLint("CustomViewStyleable")
        TypedArray attributes = mContext.obtainStyledAttributes(attrs, R.styleable.CustomTextView);
        String fontPath = null;
        try {
//        String mAdvText = attributes.getString(R.styleable.AdvTextView_setAdvText);
            fontPath = attributes.getString(R.styleable.CustomTextView_textFontPath);
        } catch (Exception ex) {
            Log.d("AvdTextView", ex.getMessage() + " and " + ex.toString());
        } finally {
            attributes.recycle();
            setTypeFace(fontPath);
        }
    }

    public void setTypeFace(String fontPath) {
        if (fontPath != null) {
            Typeface myTypeFace = Typeface.createFromAsset(this.getContext().getAssets(), fontPath);
            this.setTypeface(myTypeFace);
        }
    }

    public String getEmojiByUnicode(int unicode) {
        return new String(Character.toChars(unicode));
    }

    public void setTextForMarquee(String text) {
        /*final SpannableString ss = new SpannableString(text);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            for (int i = 0; i < text.length(); ++i) {
                if ((Character.UnicodeScript.of(text.charAt(i)) + "").equals("UNKNOWN")) {
                    ss.setSpan(new TextAppearanceSpan(mContext, R.style.Style_2_1), i, i + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                }
            }
        }*/

        super.setText(text);
    }

    public void setEmojiText(String text, int textSize, int emojiTextSize) {
        super.setTextSize(emojiTextSize);

        final SpannableString ss = new SpannableString(text);
        for (int i = 0; i < text.length(); ++i) {
            Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.of(text.charAt(i));
            if (english.contains(unicodeBlock)) {
                ss.setSpan(new AbsoluteSizeSpan(textSize, true), i, i + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
        }

        setTextAllLink(ss, text);
        super.setText(ss);
        super.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void setTextAllLink(SpannableString ss, String text) {
        String[] words = text.split(" ");
        for (String word : words) {
            word = word.replace("\n", "");

            if (Patterns.EMAIL_ADDRESS.matcher(word).matches()) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(word), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (Patterns.WEB_URL.matcher(word).matches()) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                        try {
                            Intent myIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(finalWord));
                            widget.getContext().startActivity(myIntent);
                        } catch (ActivityNotFoundException e) {
                            Toast.makeText(widget.getContext(), "No application can handle this request. Please install a Web-Browser", Toast.LENGTH_LONG).show();
                            e.printStackTrace();
                        }
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (word.startsWith("#") && word.length() >= 2) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mHashTagColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (word.startsWith("@") && word.length() >= 2) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
        }
    }

    public void setText(String text) {
//        super.setText(text);
//        super.setClickable(true);
//        super.setLongClickable(true);
//        super.setBackground(getResources().getDrawable(R.drawable.xml_custom_effects));
//        super.setTextAppearance(mContext, R.style.CustomClickEffects);
       /* char[] myText = text.toCharArray();
        for (char c : myText) {
//            if()
            Log.d("vinay", c + "");
//            if(c)
        }*/
        /*String unicode = "\uD83D\uDE18\uD83D\uDE18\uD83D\uDE18\uD83D\uDE18\uD83D\uDE18\uD83D\uDE18";
//        setText(unicode + "");
//        Toast.makeText(mContext, getEmojiByUnicode(unicode) + "", Toast.LENGTH_SHORT).show();
        for (String word : words) {
            if (text.charAt(i) == unicode) {
                Toast.makeText(mContext, "okk", Toast.LENGTH_SHORT).show();
            }

        }*/

//        String unicode = "😘";
        /*char[] ch=text.toCharArray();
        for (char aCh : ch) {
            if (aCh == unicode) {
                System.out.print(aCh + "\n");
            }
        }*/
        /*if (word.equals(unicode)) {
            Toast.makeText(mContext, "okk", Toast.LENGTH_SHORT).show();
        }*/
        /*char[] ch=text.toCharArray();
        for (char aCh : ch) {
            String s=Character.toString(aCh);
            if(!s.equals(unicode)){
                Toast.makeText(mContext, "okk", Toast.LENGTH_SHORT).show();
            }
        }*/

        /*char[] chr = text.toCharArray();
        for (Character ch : chr) {
            if (!dupMap.containsKey(ch)) {
                Toast.makeText(mContext, ch.toString() + "", Toast.LENGTH_SHORT).show();
            }
        }*/


        final SpannableString ss = new SpannableString(text);
        /*for (int i = 0; i < text.length(); ++i) {
            Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.of(text.charAt(i));
            if (english.contains(unicodeBlock)) {
//                ss.setSpan(new TextAppearanceSpan(mContext, R.style.Style_2_1), i, i + 1, Spannable.SPAN_COMPOSING);
            }
        }*/

        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            for (int i = 0; i < text.length(); ++i) {
                Log.d("Hiiden", Character.UnicodeBlock.of(text.charAt(i)) + "");
               *//* if (Character.UnicodeBlock.of(text.charAt(i))) {
                    ss.setSpan(new TextAppearanceSpan(mContext, R.style.Style_2_1), i, i + 1, Spannable.SPAN_COMPOSING);
                }*//*
            }
        }*/



        /*for (int i = 0; i < ss.length(); ++i) {
            String out = new String(ss.charAt(i) + "");

            Log.d("Hiideen", out + " ookk " + text.charAt(i) + " and " + ss.charAt(i) + "  " + ss.toString() + " and " + text.toString());
        }*/
        /*Map<Character, Integer> dupMap = new HashMap<Character, Integer>();
        dupMap.put('a', 1);
        dupMap.put('A', 2);
        dupMap.put('v', 3);
        dupMap.put('V', 4);*/
//        ColorStateList blackColor = new ColorStateList(new int[][]{new int[]{}}, new int[]{Color.BLACK});

        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            for (int i = 0; i < ss.length(); ++i) {
                Log.d("Hiideen", ss.charAt(i) + "  "+ss.toString());

//                ss.setSpan(new TextAppearanceSpan(mContext, R.style.Style_2_1), i, i + 1, 0);
            }
        }*/

        // Splitting the words by spaces
        String[] words = text.split(" ");
        for (String word : words) {
//            Log.d("test", word);
            word = word.replace("\n", "");

            if (Patterns.EMAIL_ADDRESS.matcher(word).matches()) {
                // the word is email. Set the email span
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);

                        /*if (mSmartTextCallback == null) {
                            Toast.makeText(mContext, finalWord, Toast.LENGTH_SHORT).show();
                        } else {
                            mSmartTextCallback.emailClick(finalWord);
                        }*/
                    }
                };

               /* AdvTextView.super.setOnClickListener(new OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(mContext, "setOnClickListener", Toast.LENGTH_SHORT).show();
                    }
                });
                AdvTextView.super.setOnLongClickListener(new OnLongClickListener() {
                    @Override
                    public boolean onLongClick(View v) {
                        Toast.makeText(mContext, "OnLong", Toast.LENGTH_SHORT).show();
                        return false;
                    }
                });*/
//                new onLong(mContext).setText(finalWord);
                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
//                ss.setSpan(finalWord.setBackground(getResources().getDrawable(R.drawable.xml_custom_effects)), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
                ss.setSpan(new URLSpanNoUnderline(word), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//                ss.setSpan(new ImageSpan(getResources().getDrawable(R.drawable.xml_custom_effects)), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (Patterns.WEB_URL.matcher(word).matches()) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                        try {
                            Intent myIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(finalWord));
                            widget.getContext().startActivity(myIntent);
                        } catch (ActivityNotFoundException e) {
                            Toast.makeText(widget.getContext(), "No application can handle this request. Please install a Web-Browser", Toast.LENGTH_LONG).show();
                            e.printStackTrace();
                        }
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (word.startsWith("#") && word.length() >= 2) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mHashTagColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (word.startsWith("@") && word.length() >= 2) {
                final int startIndex = text.indexOf(word);
                final int endIndex = startIndex + word.length();
                final String finalWord = word;

                ClickableSpan emailClickSpan = new ClickableSpan() {
                    @Override
                    public void onClick(View widget) {
                        setClickRippleData(ss, startIndex, endIndex);
                    }
                };

                ForegroundColorSpan emailColorSpan = new ForegroundColorSpan(Color.parseColor(mEmailColorCode));
                ss.setSpan(emailClickSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(new URLSpanNoUnderline(finalWord), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                ss.setSpan(emailColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
        }

        super.setText(ss);
//        super.setPaintFlags(View.INVISIBLE);
        super.setMovementMethod(LinkMovementMethod.getInstance());
    }

   /* @Override
    public void setFilters(InputFilter[] filters) {
        super.setFilters(getFilter());
//        Log.d("Hiideen", filters.toString() + "");
    }

    public static InputFilter[] getFilter() {
        InputFilter EMOJI_FILTER = new InputFilter() {

            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                for (int i = 0; i < source.length(); ++i) {
                    Log.d("Hiideen", source.charAt(i) + " er");
                }
                return source;
            }
        };
        return new InputFilter[]{EMOJI_FILTER};
    }*/

    private void setClickRippleData(final SpannableString ss, final int startIndex, final int endIndex) {
//        ss.setSpan(new BackgroundColorSpan(R.color.colorClickYesRippleBlue), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        AdvTextView.super.setText(ss);

        ss.setSpan(new BackgroundColorSpan(Color.parseColor("#310b0b86")), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        super.setText(ss);
        super.postDelayed(new Runnable() {
            @Override
            public void run() {
                ss.setSpan(new BackgroundColorSpan(Color.TRANSPARENT), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                AdvTextView.super.setText(ss);
//                Toast.makeText(mContext, "okkk", Toast.LENGTH_SHORT).show();
//                ss.setSpan(new BackgroundColorSpan(R.color.cardview_shadow_end_color), startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

            }
        }, 400);

        /*new CountDownTimer(1000, 1) {
            @Override
            public void onTick(long millisUntilFinished) {
                Log.d("CountDownTimer", millisUntilFinished + "");
            }

            @Override
            public void onFinish() {
                Log.d("CountDownTimer", "onFinish");

            }
        }.start();*/
    }

    public void setEmailColorCode(String emailColorCode) {
        this.mEmailColorCode = emailColorCode;
    }

    public void setUrlColorCode(String urlColorCode) {
        this.mUrlColorCode = urlColorCode;
    }

    public void setPhoneNumberColorCode(String phoneNumberColorCode) {
        this.mPhoneNumberColorCode = phoneNumberColorCode;
    }

    public void setHashTagColorCode(String hashTagColorCode) {
        this.mHashTagColorCode = hashTagColorCode;
    }

    public void setMentionColorCode(String mentionColorCode) {
        this.mMentionColorCode = mentionColorCode;
    }

    public void setSmartTextCallback(SmartTextCallback mSmartTextCallback) {
        this.mSmartTextCallback = mSmartTextCallback;
    }

    public void setDetectMentions(boolean value) {
        this.detectMentions = value;
    }

    public void setDetectHashTags(boolean value) {
        this.detectHashTags = value;
    }
}
