package com.example.smd_6a_s26_5;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.telephony.SmsManager;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity implements NamesFragment.OnNameClicked {

    final int REQUEST_CODE_SMS = 1;
    final int REQUEST_CAMERA = 2;
    Person person;
    FragmentManager manager;
    DetailFragment detailFragment;
    NamesFragment namesFragment;
    AddPersonFragment addPersonFragment;
    View detailFragView, addPersonFragView;
    Button btnCall, btnMessage, btnDelete, btnEdit, btnSetProfile;
    ImageView ivLogo;
    ActivityResultLauncher<Intent> launcherForLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

        btnCall.setOnClickListener((v)->{
            openDialer(person.getPhone());
        });
        btnMessage.setOnClickListener((v)->{
            checkPermissionForMessage();
        });
        btnSetProfile.setOnClickListener((v)->{
            checkPermissionForCamera();
        });

    }

    private void checkPermissionForCamera() {
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
        ==PackageManager.PERMISSION_GRANTED)
        {
            openCamera();
        }
        else
        {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA);
        }

    }

    private void openCamera() {
        Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        launcherForLogo.launch(i);
    }

    private void checkPermissionForMessage() {
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED)
        {
            sendSms();
        }
        else
        {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.SEND_SMS},
                    REQUEST_CODE_SMS);

        }

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if(requestCode == REQUEST_CODE_SMS)
        {
            if(grantResults.length>0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                sendSms();
            }

        }
        else if(requestCode == REQUEST_CAMERA)
        {
            if(grantResults.length>0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                openCamera();
            }
        }

    }

    private void sendSms() {

        View dialogView = LayoutInflater.from(this).inflate(R.layout.add_person_dialog_design, null);
        EditText etMessageDialog = dialogView.findViewById(R.id.etMessageDialog);
        EditText etPhoneDialog = dialogView.findViewById(R.id.etPhoneDialog);
        etPhoneDialog.setText(person.getPhone());
        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle("Send a message")
                .setView(dialogView)
                .setPositiveButton("Send", (a, b)->{
                    SmsManager
                            .getDefault()
                            .sendTextMessage(etPhoneDialog.getText().toString().trim(),
                            null,
                            etMessageDialog.getText().toString().trim(),
                                    null, null);

                    Toast.makeText(this, "Message Sent", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", (a, b)->{});
        builder.create().show();
    }

    private void openDialer(String phone) {
        Intent i = new Intent(Intent.ACTION_DIAL);
        i.setData(Uri.parse("tel:"+phone));
        startActivity(i);
    }

    private void init()
    {
        manager = getSupportFragmentManager();
        detailFragment = (DetailFragment) manager.findFragmentById(R.id.detailFragment);
        namesFragment = (NamesFragment) manager.findFragmentById(R.id.namesFragment);
        addPersonFragment = (AddPersonFragment) manager.findFragmentById(R.id.addPersonFragment);
        detailFragView = detailFragment.requireView();
        addPersonFragView = addPersonFragment.requireView();

        btnCall = detailFragView.findViewById(R.id.btnCall);
        btnDelete = detailFragView.findViewById(R.id.btnDelete);
        btnEdit = detailFragView.findViewById(R.id.btnEdit);
        btnMessage = detailFragView.findViewById(R.id.btnMessage);
        btnSetProfile = detailFragView.findViewById(R.id.btnSetProfile);
        ivLogo = detailFragView.findViewById(R.id.ivLogo);

        launcherForLogo = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                (result)->{
                    Bitmap bits = (Bitmap) result.getData().getExtras().get("data");
                    ivLogo.setImageBitmap(bits);
                }
        );


        toggleButtons(0);

    }

    private void toggleButtons(int i) {
        if(i==0)
        {
            btnMessage.setVisibility(GONE);
            btnEdit.setVisibility(GONE);
            btnCall.setVisibility(GONE);
            btnDelete.setVisibility(GONE);
            btnSetProfile.setVisibility(GONE);
            ivLogo.setVisibility(GONE);
        }
        else
        {
            btnMessage.setVisibility(VISIBLE);
            btnEdit.setVisibility(VISIBLE);
            btnCall.setVisibility(VISIBLE);
            btnDelete.setVisibility(VISIBLE);
            btnSetProfile.setVisibility(VISIBLE);
            ivLogo.setVisibility(VISIBLE);
        }
    }


    @Override
    public void onNameClicked(Person p)
    {
        // pass
        person = p;
        toggleButtons(1);
    }
}