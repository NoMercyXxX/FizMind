package com.example.fizmind

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import android.widget.ImageView
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.content.Intent
class testPerUser : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var btnBack: Button // Кнопка назад
    private var currentStep = 0 // Начинаем с 0
    private val totalSteps = 8  // Всего 8 советов


    // Массив с советами
    private val tipsData = listOf(
        Tip(
            title = "1. Учите иностранные языки",
            description = "Вы можете не стать полиглотом, но активировать клетки мозга и расширить возможности памяти сможете вполне. " +
                    "Ежедневное заучивание по паре иностранных слов приведет к ощутимому результату уже через месяц. " +
                    "Благодаря изучению иностранного языка вы разовьете способность к анализу и быстрому запоминанию информации.",
            imageRes = R.drawable.tip1
        ),
        Tip(
            title = "2. Меняйте привычные маршруты",
            description = "Наверняка ваша дорога с работы домой исхожена вдоль и поперек. " +
                    "Вы можете дойти до пункта назначения с закрытыми глазами, поэтому мозг особенно не задействован в этом процессе. " +
                    "А что если взять и перестроить маршрут, создав ему сложности и дополнительную нагрузку? Нестандартная ситуация заставит мозг работать более активно.",
            imageRes = R.drawable.tip2
        ),
        Tip(
            title = "3. Ведите здоровый образ жизни",
            description = "Эта истина известна каждому с момента сотворения мира, но разве все применяют ее на практике? А совершенно зря. " +
                    "Свежий воздух, прогулки, физические нагрузки, правильное питание и полноценный сон отлично активизируют кровообращение мозга, " +
                    "насыщают его кислородом и улучшают тонус сосудов.",
            imageRes = R.drawable.tip3
        ),
        Tip(
            title = "4. Тренируйте память",
            description = "Помните, как в школе регулярно учили стихи наизусть? Почему бы и сейчас не вернуть эту привычку? " +
                    "Вы удивитесь, но уже после пятого выученного произведения «мышца» памяти станет более тренированной.",
            imageRes = R.drawable.tip4
        ),
        Tip(
            title = "5. Узнавайте новые слова",
            description = "Все мы в повседневной жизни используем стандартный набор слов. " +
                    "Можно немного разнообразить словарный запас, используя более сложные синонимы, или привносить в речь новые для себя выражения и обороты. " +
                    "Это не только заставит мозг работать, но и улучшит память и речь.",
            imageRes = R.drawable.tip5
        ),
        Tip(
            title = "6. Разгадывайте кроссворды",
            description = "Отличные способы тренировки ума — игра в шашки и шахматы, разгадывание ребусов, головоломок, судоку и обычных кроссвордов. " +
                    "Можно начинать с простых, постепенно усложняя. " +
                    "Также сейчас появилось много интеллектуальных игр и приложений, которые тоже можно использовать для развития мышления.",
            imageRes = R.drawable.tip6
        ),
        Tip(
            title = "7. Не бойтесь посещать врача",
            description = "Сделать  полную проверку организма, сдать анализы и проконсультировавшись с проверенным специалистом. " +
                    "Жизнь бесценна по этому мы частенько забываем о своем здоровье..",
            imageRes = R.drawable.tip7
        ),

        Tip(
            title = "8. Амбидекстр (Бонус)",
            description = "Начните писать другой рукой, да по началу это покажеться странным и сложным, " +
                    "но при письме рукой которой мы меньше всего пользуемся активизируется второе полушарие нашего мозга.",
            imageRes = R.drawable.tip8
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_test_per_user)

        // Настройка отступов
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Элементы интерфейса
        progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvTipName = findViewById<TextView>(R.id.tvTipName)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val ivTipImage = findViewById<ImageView>(R.id.ivTipImage)
        btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.visibility = View.GONE  // "Назад" - изначально скрыта

        // Загружаем первый совет
        updateContent(tvTitle, tvTipName, tvDescription, ivTipImage)
        updateProgress(currentStep, totalSteps)

        // Обработка нажатия на кнопку "Далее"
        btnNext.setOnClickListener {
            if (currentStep < totalSteps - 1) {
                currentStep++
                updateContent(tvTitle, tvTipName, tvDescription, ivTipImage)
                updateProgress(currentStep, totalSteps)
                updateBackButtonVisibility()  // Добавить
            } else {
                Toast.makeText(this, "Молодец! Вы прошли все 7 советов!", Toast.LENGTH_LONG).show()
                val intent = Intent(this, NotificationSettingsActivity::class.java)
                startActivity(intent)
            }
        }
        // Обработка нажатия на кнопку "Назад"
        btnBack.setOnClickListener {
            if (currentStep > 0) {
                currentStep--
                updateContent(tvTitle, tvTipName, tvDescription, ivTipImage)
                updateProgress(currentStep, totalSteps)
                updateBackButtonVisibility()
            }
        }
    }

    // Функция кнопки назад
    private fun updateBackButtonVisibility() {
        btnBack.visibility = if (currentStep >= 1) View.VISIBLE else View.GONE
    }

    // Функция прогресс бара
    fun updateProgress(current: Int, total: Int) {
        progressBar.progress = current + 1  // шаги от 1 до 7
    }

    // Функция смены текста
    fun updateContent(title: TextView, tip: TextView, desc: TextView, image: ImageView) {
        val currentTip = tipsData[currentStep]
        title.text = "7 Действенных советов" // Заголовок не меняется
        tip.text = currentTip.title
        tip.paintFlags = tip.paintFlags or android.graphics.Paint.UNDERLINE_TEXT_FLAG
        desc.text = currentTip.description
        image.setImageResource(currentTip.imageRes)
    }

    // Вспомогательный класс для хранения данных
    data class Tip(val title: String, val description: String, val imageRes: Int)
}