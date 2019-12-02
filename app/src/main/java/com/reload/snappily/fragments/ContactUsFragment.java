package com.reload.snappily.fragments;


import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.*;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.snappily.utils.DateUtils;

import static android.app.Activity.RESULT_OK;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ContactUsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ContactUsFragment extends Fragment {

    private EditText uEdtName;
    private EditText uEdtEmailID;
    private EditText uEdtMessage;
    private TextView uTxtFileName;

    private static final int REQUEST_IMAGE = 101;
    private Uri mImageURI;
    private static final int request_read_write_storage = 100;
    private ProgressDialog mProgressDialog;
    private String hashTag = ContactUsFragment.class.getSimpleName();
    private ContactUs contactUs;

    public ContactUsFragment() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    public ContactUsFragment(String contactsName, String contactsNumber, MainActivity ourContext) {

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param contactsName   Parameter 1.
     * @param contactsNumber Parameter 2.
     * @param ourContext     Parameter 3.
     * @return A new instance of fragment ContactUsFragment.
     */

    public static ContactUsFragment newInstance(String contactsName, String contactsNumber, MainActivity ourContext) {
        return new ContactUsFragment(contactsName, contactsNumber, ourContext);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_contact_us, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Toolbar mToolbar = (Toolbar) view.findViewById(R.id.toolbar);
        /*ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        MainActivity.drawer.addDrawerListener(toggle);
        toggle.syncState();*/

        uEdtName = (EditText) view.findViewById(R.id.uEdtName);
        uEdtEmailID = (EditText) view.findViewById(R.id.uEdtEmailID);
        uEdtMessage = (EditText) view.findViewById(R.id.uEdtMessage);
        Button uBtnBrowser = (Button) view.findViewById(R.id.uBtnBrowser);
        Button uBtnSend = (Button) view.findViewById(R.id.uBtnSend);
        uTxtFileName = (TextView) view.findViewById(R.id.uTxtFileName);

        uBtnSend.setOnClickListener(new View.OnClickListener() {
            String mUserFirebaseTokan;
            String mUserUid;
            String mUserEmailID;
            String mContactedAttachment = "";

            @Override
            public void onClick(View v) {
                final FirebaseStorage storage = FirebaseStorage.getInstance();
                final StorageReference storageRef = storage.getReference();

                final String mContactedName = uEdtName.getText().toString();
                final String mContactedEmailID = uEdtEmailID.getText().toString();
                final String mContactedMessage = uEdtMessage.getText().toString();

                if (mContactedName.equals("") || mContactedName.length() < 5) {
                    uEdtName.setError("Please, Enter your correct name");
                    uEdtName.requestFocus();

                } else if (mContactedEmailID.equals("") || !isValidEmail(mContactedEmailID) || mContactedEmailID.length() < 8) {
                    uEdtEmailID.setError("Please, Enter your correct email id");
                    uEdtEmailID.requestFocus();

                } else if (mContactedMessage.equals("") || mContactedMessage.length() < 15) {
                    uEdtMessage.setError("Please, Enter your correct message");
                    uEdtMessage.requestFocus();

                } else {
                    showProgressDialog();
                    final String mContactedTimestamp = DateUtils.getCurrentTimestamp();

                    mUserEmailID = "";
                    mUserFirebaseTokan = "";
                    mUserUid = "";

                    if (mImageURI != null) {
                        final StorageReference riversRef = storageRef.child("bestWishes/images/contactUs/" + mImageURI.getLastPathSegment());
                        UploadTask uploadTask = riversRef.putFile(mImageURI);

                        uploadTask.addOnProgressListener(new OnProgressListener<UploadTask.TaskSnapshot>() {
                            @Override
                            public void onProgress(UploadTask.TaskSnapshot taskSnapshot) {
                                double progress = (100.0 * taskSnapshot.getBytesTransferred()) / taskSnapshot.getTotalByteCount();
                                Log.d(hashTag, "Upload is " + progress + "% done");
                            }
                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception exception) {
                                Toast.makeText(MainActivity.ourContext, exception.getMessage() + "", Toast.LENGTH_LONG).show();
                            }
                        }).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                riversRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                    @Override
                                    public void onSuccess(Uri uri) {
                                        mContactedAttachment = uri.toString();
                                        contactUs = new ContactUs(mUserEmailID, mUserFirebaseTokan, mUserUid, mContactedName, mContactedEmailID, mContactedMessage, mContactedAttachment, mContactedTimestamp);
                                        sendMessage(contactUs);
                                    }
                                });
                            }
                        });
                    } else {
                        contactUs = new ContactUs(mUserEmailID, mUserFirebaseTokan, mUserUid, mContactedName, mContactedEmailID, mContactedMessage, mContactedAttachment, mContactedTimestamp);
                        sendMessage(contactUs);
                    }
                }
            }
        });

        uBtnBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mayRequestStorage()) {
                    hideProgressDialog();
                    requestForImage();
                }
            }
        });
    }

    private void sendMessage(ContactUs contactUs) {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        firebaseDatabase.getReference().child("ContactUs").getRef().push().setValue(contactUs, new DatabaseReference.CompletionListener() {
            @Override
            public void onComplete(DatabaseError error, @NonNull DatabaseReference reference) {
                if (error != null) {
                } else {
                    showDialogSendSuccessful();
                }
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void showDialogSendSuccessful() {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(MainActivity.ourContext, R.style.NewDialogTransparent);
        View view = LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_send_successful, null);
        alertDialogBuilder.setView(view);

        final AlertDialog alertDialog = alertDialogBuilder.create();

        TextView uTxtMessage = (TextView) view.findViewById(R.id.uTxtDateView);

        ImageView uImgClose = (ImageView) view.findViewById(R.id.uImgClose);

        uTxtMessage.setText("● Thank you for your inquiry. We are excited to hear from you, In response to your inquiries, we should see you shortly. Till then you can enjoy this new offer.\n" +
                "\n" +
                "● If you have additional questions, please contact us.\n" +
                "\n" +
                "● Thank you!\n" +
                "\n" +
                "● Your smile will be marked in our notes.\n" +
                "\n" +
                "● Keep playing\n" +
                "\n" +
                "Best wishes\n" +
                "\n");

        uImgClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hideProgressDialog();
                clearComponents();
                alertDialog.dismiss();
            }
        });

        alertDialog.setCancelable(false);
        alertDialog.show();
    }

    @SuppressLint("SetTextI18n")
    private void clearComponents() {
        uEdtName.setText("");
        uEdtEmailID.setText("");
        uEdtMessage.setText("");
        uTxtFileName.setText("No file selected");
        mImageURI = Uri.parse("");
    }

    public static boolean isValidEmail(CharSequence target) {
        return target != null && android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
    }

    private void requestForImage() {
        hideProgressDialog();
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//                intent.putExtra(Intent.EXTRA, true);
        startActivityForResult(intent, REQUEST_IMAGE);
    }

    private boolean mayRequestStorage() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(MainActivity.ourContext, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                if (shouldShowRequestPermissionRationale(Manifest.permission.READ_EXTERNAL_STORAGE)) {
                    requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, request_read_write_storage);
                } else {
                    requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, request_read_write_storage);
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == REQUEST_IMAGE && resultCode == RESULT_OK) {
            mImageURI = data.getData();
            uTxtFileName.setText(getNameOfImage(mImageURI));
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    private String getNameOfImage(Uri mImageURI) {
        @SuppressLint("Recycle")
        Cursor returnCursor = MainActivity.ourContext.getContentResolver().query(mImageURI, null, null, null, null);
        if (returnCursor != null) {
            int nameIndex = returnCursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
            int sizeIndex = returnCursor.getColumnIndex(OpenableColumns.SIZE);
            returnCursor.moveToFirst();
            return returnCursor.getString(nameIndex);
        } else {
            return "myImage.jpg";
        }
    }


    public void showProgressDialog() {
        if (mProgressDialog == null) {
            try {
                mProgressDialog = new ProgressDialog(MainActivity.ourContext);
                mProgressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                mProgressDialog.getWindow().setDimAmount(0.1f);
                mProgressDialog.setIndeterminate(true);
                mProgressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
                mProgressDialog.setCancelable(false);
                mProgressDialog.show();
                mProgressDialog.setContentView(R.layout.layout_custom_progress);
            } catch (Exception ex) {
                Log.d(hashTag, ex.getMessage());
            }
        } else {
            mProgressDialog.show();
        }
    }

    public void hideProgressDialog() {
        if (mProgressDialog != null && mProgressDialog.isShowing()) {
            mProgressDialog.hide();
        }
    }
}
