package com.reload.snappily.fragments


import ai.api.BuildConfig
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.reload.snappily.MainActivity

import com.reload.snappily.R

/**
 * A simple [Fragment] subclass.
 * Use the [AboutUsFragment.newInstance] factory method to
 * create an instance of this fragment.
 *
 */
class AboutUsFragment : androidx.fragment.app.Fragment {

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: AboutUsFragment? = null

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment AssistantFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): AboutUsFragment {
            /*if (ourInstance == null) {
                ourInstance = AssistantFragment(contactsName, contactsNumber, ourContext)
            }
            return ourInstance!!*/
            return AboutUsFragment(contactsName, contactsNumber, ourContext)
        }
    }

    constructor() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    constructor(contactsName: String, contactsNumber: String, ourContext: MainActivity) {

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_about_us, container, false)
    }

    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mToolbar = view.findViewById<View>(R.id.toolbar) as Toolbar
        /* val toggle = ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
         MainActivity.drawer.addDrawerListener(toggle)
         toggle.syncState()*/

        val uTxtVersionCode = view.findViewById(R.id.uTxtVersionCode) as TextView
        uTxtVersionCode.text = "Version " + BuildConfig.VERSION_NAME

        val uWhats_new = view.findViewById(R.id.uWhats_new) as androidx.cardview.widget.CardView
        uWhats_new.setOnClickListener {
            var link = "market://details?id="
            try {
                MainActivity.ourContext.packageManager.getPackageInfo("com.android.vending", 0)
            } catch (e: PackageManager.NameNotFoundException) {
                e.printStackTrace()
                link = "https://play.google.com/store/apps/details?id="
            }
            MainActivity.ourContext.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link + MainActivity.ourContext.packageName)))
        }

        val uVisit_website = view.findViewById(R.id.uVisit_website) as androidx.cardview.widget.CardView
        uVisit_website.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uVisit_website", //Toast.LENGTH_SHORT).show();
        }

        val uContact_us = view.findViewById(R.id.uContact_us) as androidx.cardview.widget.CardView
        uContact_us.setOnClickListener {
            /*val blankFragment = ContactUsFragment.newInstance("Assistant", "9067200660", MainActivity.ourContext)
            val fragmentTransaction = MainActivity.ourContext.supportFragmentManager.beginTransaction()
//            MainActivity.ourContext.supportFragmentManager.popBackStack()
            fragmentTransaction.replace(R.id.uMainFragment, blankFragment, blankFragment.getTag())
            fragmentTransaction.addToBackStack(null)
            fragmentTransaction.commit()*/
        }

        val uPrivacy_policy = view.findViewById(R.id.uPrivacy_policy) as androidx.cardview.widget.CardView
        uPrivacy_policy.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uPrivacy_policy", //Toast.LENGTH_SHORT).show();
        }

        val uTerms_of_service = view.findViewById(R.id.uTerms_of_service) as androidx.cardview.widget.CardView
        uTerms_of_service.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uTerms_of_service", //Toast.LENGTH_SHORT).show();
        }

        val uRefund_policy = view.findViewById(R.id.uRefund_policy) as androidx.cardview.widget.CardView
        uRefund_policy.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uRefund_policy", //Toast.LENGTH_SHORT).show();
        }

        val uFacebook = view.findViewById(R.id.uFacebook) as androidx.cardview.widget.CardView
        uFacebook.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uFacebook", //Toast.LENGTH_SHORT).show();
        }

        val uInstagram = view.findViewById(R.id.uInstagram) as androidx.cardview.widget.CardView
        uInstagram.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uTwitter", //Toast.LENGTH_SHORT).show();
        }

        val uYoutube = view.findViewById(R.id.uYoutube) as androidx.cardview.widget.CardView
        uYoutube.setOnClickListener {
            //Toast.makeText(AboutUsActivity.this, "uGoogle_plus", //Toast.LENGTH_SHORT).show();
        }
    }
}
