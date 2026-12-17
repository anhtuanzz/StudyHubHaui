package vn.edu.haui.studyhub.ui.student;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import vn.edu.haui.studyhub.R;
import vn.edu.haui.studyhub.database.DatabaseHelper;
import vn.edu.haui.studyhub.model.QuizQuestion;
import vn.edu.haui.studyhub.util.SessionManager;

public class QuizActivity extends AppCompatActivity {
    private List<QuizQuestion> questions;
    private String[] userAnswers;
    private int index = 0;
    private boolean isUpdatingUi = false;

    private TextView tvStep, tvQLabel, tvQText, btnNext;
    private ProgressBar pb;
    private RadioGroup rg;
    private RadioButton rbA, rbB, rbC, rbD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        DatabaseHelper db = new DatabaseHelper(this);
        SessionManager session = new SessionManager(this);
        int quizId = getIntent().getIntExtra("quiz_id", -1);
        int pkgId = getIntent().getIntExtra("package_id", -1);
        String title = getIntent().getStringExtra("quiz_title");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        ((TextView) findViewById(R.id.tvQuizHeader)).setText(
                (title != null && !title.trim().isEmpty()) ? title : "Bài kiểm tra");

        questions = db.getQuizQuestions(quizId);
        if (questions == null || questions.isEmpty()) {
            Toast.makeText(this, "Gói học này chưa có câu hỏi kiểm tra!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        userAnswers = new String[questions.size()];

        tvStep = findViewById(R.id.tvQuizStep);
        pb = findViewById(R.id.pbQuiz);
        tvQLabel = findViewById(R.id.tvQuestionLabel);
        tvQText = findViewById(R.id.tvQuestionText);
        rg = findViewById(R.id.rgOptions);
        rbA = findViewById(R.id.rbA);
        rbB = findViewById(R.id.rbB);
        rbC = findViewById(R.id.rbC);
        rbD = findViewById(R.id.rbD);
        btnNext = findViewById(R.id.btnNextQuestion);

        rg.setOnCheckedChangeListener((group, checkedId) -> {
            if (isUpdatingUi) {
                return;
            }
            if (checkedId == R.id.rbA) userAnswers[index] = "A";
            else if (checkedId == R.id.rbB) userAnswers[index] = "B";
            else if (checkedId == R.id.rbC) userAnswers[index] = "C";
            else if (checkedId == R.id.rbD) userAnswers[index] = "D";
        });

        findViewById(R.id.btnPrevQuestion).setOnClickListener(v -> {
            if (index > 0) {
                index--;
                renderQuestion();
            }
        });

        btnNext.setOnClickListener(v -> {
            if (index < questions.size() - 1) {
                index++;
                renderQuestion();
            } else {
                int correct = 0;
                for (int i = 0; i < questions.size(); i++) {
                    String rightAnswer = questions.get(i).dapAnDung;
                    if (rightAnswer != null && rightAnswer.equalsIgnoreCase(userAnswers[i])) {
                        correct++;
                    }
                }
                if (pkgId > 0) {
                    db.updateLearningProgress(session.getMaSv(), pkgId, 20);
                }
                new AlertDialog.Builder(this)
                        .setTitle("Kết quả bài kiểm tra")
                        .setMessage("Bạn trả lời đúng " + correct + "/" + questions.size() + " câu hỏi!\nTiến độ học tập đã được cập nhật.")
                        .setPositiveButton("Hoàn thành", (d, w) -> finish())
                        .setCancelable(false)
                        .show();
            }
        });

        renderQuestion();
    }

    private void renderQuestion() {
        QuizQuestion q = questions.get(index);
        tvStep.setText("Câu " + (index + 1) + "/" + questions.size());
        pb.setProgress(((index + 1) * 100) / questions.size());
        tvQLabel.setText("Câu hỏi " + (index + 1));
        tvQText.setText(q.noiDungCauHoi);
        rbA.setText(q.dapAnA);
        rbB.setText(q.dapAnB);
        rbC.setText(q.dapAnC);
        rbD.setText(q.dapAnD);

        isUpdatingUi = true;
        rg.clearCheck();
        if ("A".equals(userAnswers[index])) rbA.setChecked(true);
        else if ("B".equals(userAnswers[index])) rbB.setChecked(true);
        else if ("C".equals(userAnswers[index])) rbC.setChecked(true);
        else if ("D".equals(userAnswers[index])) rbD.setChecked(true);
        isUpdatingUi = false;

        btnNext.setText(index == questions.size() - 1 ? "Nộp bài" : "Câu tiếp");
    }
}
