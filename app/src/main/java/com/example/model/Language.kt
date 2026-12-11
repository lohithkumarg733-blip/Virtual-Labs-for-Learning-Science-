package com.example.model

enum class AppLanguage(val code: String, val displayName: String, val shortLabel: String) {
    EN("en", "English", "ENG"),
    KN("kn", "ಕನ್ನಡ", "ಕನ್ನಡ"),
    HI("hi", "हिन्दी", "हिन्दी");

    fun next(): AppLanguage = when (this) {
        EN -> KN
        KN -> HI
        HI -> EN
    }
}

private data class LocalizedString(val en: String, val kn: String, val hi: String)

object Strings {
    fun get(key: String, lang: AppLanguage): String {
        val entry = translations[key] ?: return key
        return when (lang) {
            AppLanguage.EN -> entry.en
            AppLanguage.KN -> entry.kn
            AppLanguage.HI -> entry.hi
        }
    }

    fun pick(lang: AppLanguage, en: String, kn: String, hi: String): String = when (lang) {
        AppLanguage.EN -> en
        AppLanguage.KN -> kn
        AppLanguage.HI -> hi.ifEmpty { en }
    }

    private val translations = mapOf(
        "app_title" to LocalizedString(
            "Virtual Labs for Science",
            "ವಿಜ್ಞಾನ ವರ್ಚುವಲ್ ಲ್ಯಾಬ್‌ಗಳು",
            "विज्ञान वर्चुअल लैब"
        ),
        "app_tagline" to LocalizedString(
            "Interactive STEM simulations & curriculum experiments",
            "ಸಂವಾದಾತ್ಮಕ STEM ಸಿಮ್ಯುಲೇಶನ್‌ಗಳು ಮತ್ತು ಪ್ರಾಯೋಗಿಕ ಕಲಿಕೆ",
            "इंटरैक्टिव STEM सिमुलेशन और पाठ्यक्रम प्रयोग"
        ),
        "onboarding_title" to LocalizedString(
            "Student & Teacher Onboarding",
            "ವಿದ್ಯಾರ್ಥಿ ಮತ್ತು ಶಿಕ್ಷಕರ ನೋಂದಣಿ",
            "छात्र और शिक्षक पंजीकरण"
        ),
        "onboarding_subtitle" to LocalizedString(
            "Fill all required details to verify and login",
            "ಲಾಗಿನ್ ಆಗಲು ಎಲ್ಲಾ ಅಗತ್ಯ ವಿವರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ",
            "सत्यापन और लॉगिन के लिए सभी आवश्यक विवरण भरें"
        ),
        "full_name" to LocalizedString("Full Name", "ಪೂರ್ಣ ಹೆಸರು", "पूरा नाम"),
        "grade_class" to LocalizedString("Grade / Class", "ತರಗತಿ / ಗ್ರೇಡ್", "कक्षा / श्रेणी"),
        "subject_specialty" to LocalizedString("Teaching Subject", "ಬೋಧನಾ ವಿಷಯ", "शिक्षण विषय"),
        "roll_number" to LocalizedString("Roll / Reg Number", "ರೋಲ್ / ನೋಂದಣಿ ಸಂಖ್ಯೆ", "रोल / पंजीकरण संख्या"),
        "teacher_id" to LocalizedString("Teacher / Employee ID", "ಶಿಕ್ಷಕರ / ಉದ್ಯೋಗಿ ಐಡಿ", "शिक्षक / कर्मचारी आईडी"),
        "school_name" to LocalizedString("School / Institute Name", "ಶಾಲೆ / ಕಾಲೇಜಿನ ಹೆಸರು", "स्कूल / संस्थान का नाम"),
        "role_student" to LocalizedString("Student", "ವಿದ್ಯಾರ್ಥಿ", "छात्र"),
        "role_teacher" to LocalizedString("Teacher", "ಶಿಕ್ಷಕರು", "शिक्षक"),
        "verify_via" to LocalizedString("Verify Using", "ಪರಿಶೀಲನಾ ವಿಧಾನ", "सत्यापन माध्यम"),
        "phone_number" to LocalizedString("Phone Number", "ಮೊಬೈಲ್ ಸಂಖ್ಯೆ", "फ़ोन नंबर"),
        "phone_hint" to LocalizedString("10-digit mobile number", "10-ಅಂಕಿಯ ಮೊಬೈಲ್ ಸಂಖ್ಯೆ", "10-अंकीय मोबाइल नंबर"),
        "gmail_address" to LocalizedString("Gmail Address", "ಜಿಮೇಲ್ ವಿಳಾಸ (Gmail)", "जीमेल पता"),
        "gmail_hint" to LocalizedString("name@gmail.com", "name@gmail.com", "name@gmail.com"),
        "change_contact" to LocalizedString("Change", "ಬದಲಾಯಿಸಿ", "बदलें"),
        "send_otp" to LocalizedString("Send OTP", "OTP ಕಳುಹಿಸಿ", "OTP भेजें"),
        "otp_verification" to LocalizedString("OTP Verification", "OTP ಪರಿಶೀಲನೆ", "OTP सत्यापन"),
        "enter_otp" to LocalizedString("Enter 6-digit OTP", "6-ಅಂಕಿಯ OTP ನಮೂದಿಸಿ", "6-अंकीय OTP दर्ज करें"),
        "simulated_otp" to LocalizedString("Verification Code", "ಪರಿಶೀಲನಾ ಕೋಡ್", "सत्यापन कोड"),
        "autofill_otp" to LocalizedString("Auto-fill", "ಸ್ವಯಂ ಭರ್ತಿ", "स्वतः भरें"),
        "resend_otp" to LocalizedString("Resend Code", "ಮತ್ತೆ ಕಳುಹಿಸಿ", "पुनः भेजें"),
        "verify_enter" to LocalizedString("Verify & Login", "ಪರಿಶೀಲಿಸಿ ಮತ್ತು ಲಾಗಿನ್ ಆಗಿ", "सत्यापित करें और लॉगिन करें"),
        "err_fill_all" to LocalizedString(
            "Please fill all required details before continuing.",
            "ಮುಂದುವರಿಯುವ ಮೊದಲು ಎಲ್ಲಾ ಅಗತ್ಯ ವಿವರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ.",
            "आगे बढ़ने से पहले कृपया सभी आवश्यक विवरण भरें।"
        ),
        "err_full_name" to LocalizedString(
            "Full Name is required (min 2 characters)",
            "ಪೂರ್ಣ ಹೆಸರು ಅಗತ್ಯವಿದೆ (ಕನಿಷ್ಠ 2 ಅಕ್ಷರಗಳು)",
            "पूरा नाम आवश्यक है (न्यूनतम 2 अक्षर)"
        ),
        "err_grade_class" to LocalizedString(
            "Please select your Grade / Class",
            "ದಯವಿಟ್ಟು ನಿಮ್ಮ ತರಗತಿಯನ್ನು ಆಯ್ಕೆಮಾಡಿ",
            "कृपया अपनी कक्षा / श्रेणी चुनें"
        ),
        "err_subject_specialty" to LocalizedString(
            "Please select your Teaching Subject",
            "ದಯವಿಟ್ಟು ನಿಮ್ಮ ಬೋಧನಾ ವಿಷಯವನ್ನು ಆಯ್ಕೆಮಾಡಿ",
            "कृपया अपना शिक्षण विषय चुनें"
        ),
        "err_roll_number" to LocalizedString("Roll / Reg Number is required", "ರೋಲ್ / ನೋಂದಣಿ ಸಂಖ್ಯೆ ಅಗತ್ಯವಿದೆ", "रोल / पंजीकरण संख्या आवश्यक है"),
        "err_teacher_id" to LocalizedString("Teacher / Employee ID is required", "ಶಿಕ್ಷಕರ ಐಡಿ ಅಗತ್ಯವಿದೆ", "शिक्षक आईडी आवश्यक है"),
        "err_school_name" to LocalizedString("School / Institute Name is required", "ಶಾಲೆ / ಕಾಲೇಜಿನ ಹೆಸರು ಅಗತ್ಯವಿದೆ", "स्कूल / संस्थान का नाम आवश्यक है"),
        "err_phone_invalid" to LocalizedString("Enter a valid 10-digit mobile number", "ಮಾನ್ಯವಾದ 10-ಅಂಕಿಯ ಮೊಬೈಲ್ ಸಂಖ್ಯೆ ನಮೂದಿಸಿ", "मान्य 10-अंकीय मोबाइल नंबर दर्ज करें"),
        "err_gmail_invalid" to LocalizedString("Enter a valid @gmail.com address", "ಮಾನ್ಯವಾದ @gmail.com ವಿಳಾಸವನ್ನು ನಮೂದಿಸಿ", "मान्य @gmail.com पता दर्ज करें"),
        "err_otp_invalid" to LocalizedString(
            "Invalid 6-digit OTP. Please enter the exact verification code.",
            "ತಪ್ಪಾದ 6-ಅಂಕಿಯ OTP. ದಯವಿಟ್ಟು ಸರಿಯಾದ ಕೋಡ್ ನಮೂದಿಸಿ.",
            "अमान्य 6-अंकीय OTP। कृपया सही सत्यापन कोड दर्ज करें।"
        ),
        "fields_progress" to LocalizedString(
            "Required Details Completed",
            "ಭರ್ತಿಯಾದ ಅಗತ್ಯ ವಿವರಗಳು",
            "आवश्यक विवरण पूर्ण हुए"
        ),
        "fill_all_hint" to LocalizedString(
            "Fill every field and verify OTP via Phone or Gmail to login.",
            "ಲಾಗಿನ್ ಆಗಲು ಎಲ್ಲಾ ವಿವರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ ಮತ್ತು ಫೋನ್ ಅಥವಾ ಜಿಮೇಲ್ OTP ಪರಿಶೀಲಿಸಿ.",
            "लॉगिन करने के लिए सभी विवरण भरें और फ़ोन या जीमेल से OTP सत्यापित करें।"
        ),
        "teacher_panel" to LocalizedString("Teacher Control Panel", "ಶಿಕ್ಷಕರ ನಿಯಂತ್ರಣ ಫಲಕ", "शिक्षक नियंत्रण पैनल"),
        "post_announcement" to LocalizedString("Post Lab Announcement", "ಲ್ಯಾಬ್ ಪ್ರಕಟಣೆ ಪ್ರಕಟಿಸಿ", "लैब सूचना पोस्ट करें"),
        "student_issues" to LocalizedString("Student Issue Queue", "ವಿದ್ಯಾರ್ಥಿಗಳ ದೂರುಗಳು", "छात्र समस्या कतार"),
        "teacher_answer_key" to LocalizedString("Teacher Answer Key", "ಶಿಕ್ಷಕರ ಉತ್ತರ ಕೀಲಿ", "शिक्षक उत्तर कुंजी"),
        "logout" to LocalizedString("Logout", "ಲಾಗ್ ಔಟ್", "लॉग आउट"),
        "welcome_back" to LocalizedString("Welcome", "ಸುಸ್ವಾಗತ", "स्वागत है"),
        "dashboard" to LocalizedString("Dashboard", "ಮುಖಪುಟ", "डैशबोर्ड"),
        "all_subjects" to LocalizedString("All Subjects", "ಎಲ್ಲಾ ವಿಷಯಗಳು", "सभी विषय"),
        "physics" to LocalizedString("Physics", "ಭೌತಶಾಸ್ತ್ರ", "भौतिक विज्ञान"),
        "chemistry" to LocalizedString("Chemistry", "ರಸಾಯನಶಾಸ್ತ್ರ", "रसायन विज्ञान"),
        "biology" to LocalizedString("Biology", "ಜೀವಶಾಸ್ತ್ರ", "जीव विज्ञान"),
        "search_hint" to LocalizedString(
            "Search experiments (e.g. Ohm, Pendulum, Titration)...",
            "ಪ್ರಯೋಗಗಳನ್ನು ಹುಡುಕಿ (ಉದಾ: ಓಮ್ ನಿಯಮ, ಲೋಲಕ, ಟೈಟ್ರೇಶನ್)...",
            "प्रयोग खोजें (जैसे ओम नियम, लोलक, अनुमापन)..."
        ),
        "filter_all" to LocalizedString("All", "ಎಲ್ಲಾ", "सभी"),
        "difficulty_easy" to LocalizedString("Easy", "ಸುಲಭ", "आसान"),
        "difficulty_medium" to LocalizedString("Medium", "ಮಧ್ಯಮ", "मध्यम"),
        "difficulty_advanced" to LocalizedString("Advanced", "ಸುಧಾರಿತ", "उन्नत"),
        "tab_aim" to LocalizedString("1. Aim & Syllabus", "೧. ಉದ್ದೇಶ ಮತ್ತು ಪಠ್ಯಕ್ರಮ", "1. उद्देश्य और पाठ्यक्रम"),
        "tab_apparatus" to LocalizedString("2. Apparatus & Theory", "೨. ಉಪಕರಣ & ಸಿದ್ಧಾಂತ", "2. उपकरण और सिद्धांत"),
        "tab_simulation" to LocalizedString("3. Interactive Simulation", "೩. ಸಂವಾದಾತ್ಮಕ ಸಿಮ್ಯುಲೇಶನ್", "3. इंटरैक्टिव सिमुलेशन"),
        "tab_observation" to LocalizedString("4. Observation Table", "೪. ವೀಕ್ಷಣಾ ಕೋಷ್ಟಕ", "4. प्रेक्षण तालिका"),
        "tab_graph" to LocalizedString("5. Graph & Calculation", "೫. ಗ್ರಾಫ್ & ಲೆಕ್ಕಾಚಾರ", "5. ग्राफ़ और गणना"),
        "tab_assessment" to LocalizedString("6. Assessment Quiz", "೬. ಮೌಲ್ಯಮಾಪನ ರಸಪ್ರಶ್ನೆ", "6. मूल्यांकन प्रश्नोत्तरी"),
        "launch_lab" to LocalizedString("Launch Virtual Lab", "ವರ್ಚುವಲ್ ಲ್ಯಾಬ್ ಪ್ರಾರಂಭಿಸಿ", "वर्चुअल लैब शुरू करें"),
        "experiments_count" to LocalizedString("experiments", "ಪ್ರಯೋಗಗಳು", "प्रयोग"),
        "duration_min" to LocalizedString("mins", "ನಿಮಿಷಗಳು", "मिनट"),
        "syllabus_cbse" to LocalizedString("CBSE / State Curriculum", "ಕರ್ನಾಟಕ ರಾಜ್ಯ / CBSE ಪಠ್ಯಕ್ರಮ", "CBSE / राज्य पाठ्यक्रम"),
        "log_reading" to LocalizedString("Log to Observation Table", "ಕೋಷ್ಟಕಕ್ಕೆ ದಾಖಲಿಸಿ", "प्रेक्षण तालिका में दर्ज करें"),
        "reset_simulation" to LocalizedString("Reset Simulation", "ಮರುಹೊಂದಿಸಿ", "सिमुलेशन रीसेट करें"),
        "export_csv" to LocalizedString("Export Data (CSV / Text)", "ಡೇಟಾ ರಫ್ತು ಮಾಡಿ", "डेटा निर्यात करें (CSV / टेक्स्ट)"),
        "clear_logs" to LocalizedString("Clear Table", "ಕೋಷ್ಟಕ ತೆರವುಗೊಳಿಸಿ", "तालिका साफ़ करें"),
        "add_custom_trial" to LocalizedString("Add Trial Row", "ಹೊಸ ಸಾಲು ಸೇರಿಸಿ", "नई पंक्ति जोड़ें"),
        "slope" to LocalizedString("Calculated Slope", "ಲೆಕ್ಕಹಾಕಿದ ಇಳಿಜಾರು (Slope)", "गणना की गई ढलान (Slope)"),
        "theory_value" to LocalizedString("Theoretical Expected", "ಸಿದ್ಧಾಂತ ನಿರೀಕ್ಷಿತ ಮೌಲ್ಯ", "सैद्धांतिक अपेक्षित मान"),
        "error_percentage" to LocalizedString("Percentage Error", "ಶೇಕಡಾವಾರು ದೋಷ", "प्रतिशत त्रुटि"),
        "quiz_score" to LocalizedString("Your Quiz Score", "ನಿಮ್ಮ ರಸಪ್ರಶ್ನೆ ಅಂಕ", "आपका प्रश्नोत्तरी स्कोर"),
        "submit_answers" to LocalizedString("Submit & Check Answers", "ಉತ್ತರಗಳನ್ನು ಪರಿಶೀಲಿಸಿ", "उत्तर सबमिट करें और जांचें"),
        "retake_quiz" to LocalizedString("Retake Quiz", "ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ", "फिर से प्रयास करें"),
        "correct" to LocalizedString("Correct!", "ಸರಿ!", "सही!"),
        "incorrect" to LocalizedString("Incorrect", "ತಪ್ಪಾಗಿದೆ", "गलत"),
        "feedback_fab" to LocalizedString("Feedback & Issues", "ದೂರು / ಪ್ರತಿಕ್ರಿಯೆ", "प्रतिक्रिया / समस्या"),
        "report_issue" to LocalizedString("Lab Feedback & Issue Reporting", "ಪ್ರಯೋಗಾಲಯ ದೂರು ಮತ್ತು ಸಲಹೆಗಳು", "लैब प्रतिक्रिया और समस्या रिपोर्ट"),
        "category_equipment" to LocalizedString("Equipment / Canvas Glitch", "ಉಪಕರಣ / ಸಿಮ್ಯುಲೇಶನ್ ದೋಷ", "उपकरण / सिमुलेशन त्रुटि"),
        "category_calc" to LocalizedString("Calculation / Formula Error", "ಲೆಕ್ಕಾಚಾರ / ಸೂತ್ರದ ದೋಷ", "गणना / सूत्र त्रुटि"),
        "category_content" to LocalizedString("Content / Syllabus Clarification", "ವಿಷಯ / ಪಠ್ಯಕ್ರಮ ವಿವರಣೆ", "सामग्री / पाठ्यक्रम स्पष्टीकरण"),
        "category_feature" to LocalizedString("Feature Request", "ಹೊಸ ವೈಶಿಷ್ಟ್ಯ ಕೋರಿಕೆ", "नई सुविधा अनुरोध"),
        "category_kannada" to LocalizedString("Translation Suggestion", "ಭಾಷಾ ಅನುವಾದ ತಿದ್ದುಪಡಿ", "अनुवाद सुधार सुझाव"),
        "severity_low" to LocalizedString("Low", "ಕಡಿಮೆ", "कम"),
        "severity_med" to LocalizedString("Medium", "ಮಧ್ಯಮ", "मध्यम"),
        "severity_high" to LocalizedString("High", "ಹೆಚ್ಚು", "उच्च"),
        "severity_crit" to LocalizedString("Critical", "ತೀವ್ರ", "गंभीर"),
        "submit_ticket" to LocalizedString("Submit Feedback Ticket", "ದೂರು ಸಲ್ಲಿಸಿ", "प्रतिक्रिया टिकट सबमिट करें"),
        "notifications_title" to LocalizedString("Lab Notification Center", "ಪ್ರಕಟಣೆ ಕೇಂದ್ರ", "लैब सूचना केंद्र"),
        "mark_all_read" to LocalizedString("Mark All as Read", "ಎಲ್ಲವನ್ನೂ ಓದಲಾಗಿದೆ ಎಂದು ಗುರುತಿಸಿ", "सभी को पढ़ा हुआ चिह्नित करें"),
        "no_notifications" to LocalizedString("No new announcements at this time", "ಯಾವುದೇ ಹೊಸ ಪ್ರಕಟಣೆಗಳಿಲ್ಲ", "इस समय कोई नई सूचना नहीं है"),
        "offline_ready" to LocalizedString("100% Offline Capable", "೧೦೦% ಆಫ್‌ಲೈನ್‌ನಲ್ಲಿ ಲಭ್ಯ", "100% ऑफ़लाइन सक्षम"),
        "switch_lang" to LocalizedString("ಕನ್ನಡ", "हिन्दी", "ENG")
    )
}