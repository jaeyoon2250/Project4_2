package kr.ac.kopo.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Switch swch;
    LinearLayout container;
    RadioGroup rg;
    RadioButton rb_dog, rb_cat;
    ImageView imgview;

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

        swch = findViewById(R.id.swch);
        container = findViewById(R.id.container);
        rg = findViewById(R.id.rg);
        Button btn_finish = findViewById(R.id.btn_finish);
        Button btn_reset = findViewById(R.id.btn_reset);
        imgview = findViewById(R.id.imgview);
        rb_dog = findViewById(R.id.rb_dog);
        rb_cat = findViewById(R.id.rb_cat);

        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                int imgvRes = 0;
                if(checkedId == rb_dog.getId())
                    imgvRes = R.drawable.dog;
                else if(checkedId == rb_cat.getId())
                    imgvRes = R.drawable.cat;
                else
                    imgvRes = R.drawable.rabbit;

                imgview.setImageResource(imgvRes);
            }
        });
        swch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked) {
                    swch.setText("시작함");
                    container.setVisibility(View.VISIBLE);
                }
                else {
                    swch.setText("시작안함");
                    container.setVisibility(View.INVISIBLE);
                }
            }
        });
        btn_finish.setOnClickListener(btnListener);
        btn_reset.setOnClickListener(btnListener);
    }
    View.OnClickListener btnListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            int clickedId = v.getId();
            if(clickedId == R.id.btn_finish)
                finish();
            else {
                rg.clearCheck();
                imgview.setImageResource(0);
                swch.setChecked(false);
            }
        }
    };
}