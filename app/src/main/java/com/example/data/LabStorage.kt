package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.AppLanguage
import com.example.model.FeedbackTicket
import com.example.model.NotificationItem
import com.example.model.ObservationRow
import com.example.model.StudentProfile
import org.json.JSONArray
import org.json.JSONObject

class LabStorage(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("virtual_labs_prefs", Context.MODE_PRIVATE)

    // Language
    fun getLanguage(): AppLanguage {
        return when (prefs.getString("app_lang", "en")) {
            "kn" -> AppLanguage.KN
            "hi" -> AppLanguage.HI
            else -> AppLanguage.EN
        }
    }

    fun setLanguage(language: AppLanguage) {
        prefs.edit().putString("app_lang", language.code).apply()
    }

    // Student Profile
    fun getStudentProfile(): StudentProfile? {
        val jsonStr = prefs.getString("student_profile", null) ?: return null
        return try {
            val obj = JSONObject(jsonStr)
            val compIds = mutableSetOf<String>()
            val compArr = obj.optJSONArray("completedIds")
            if (compArr != null) {
                for (i in 0 until compArr.length()) {
                    compIds.add(compArr.getString(i))
                }
            }
            val role = obj.optString("role", "Student")
            val validRole = role.equals("Student", ignoreCase = true) || role.equals("Teacher", ignoreCase = true)
            val fullName = obj.optString("fullName", "").trim()
            val rollNumber = obj.optString("rollNumber", "").trim()
            val schoolName = obj.optString("schoolName", "").trim()
            val phoneNumber = obj.optString("phoneNumber", "").trim()
            val email = obj.optString("email", "").trim()
            val isVerified = obj.optBoolean("isVerified", false)
            if (!validRole ||
                !isVerified ||
                fullName.isEmpty() ||
                rollNumber.isEmpty() ||
                schoolName.isEmpty() ||
                (phoneNumber.isEmpty() && email.isEmpty())
            ) {
                return null
            }
            StudentProfile(
                fullName = fullName,
                gradeClass = obj.optString("gradeClass", "Class 10"),
                rollNumber = rollNumber,
                schoolName = schoolName,
                role = if (role.equals("Teacher", ignoreCase = true)) "Teacher" else "Student",
                phoneNumber = phoneNumber,
                email = email,
                isVerified = true,
                completedExperimentIds = compIds,
                totalTrialsRecorded = obj.optInt("totalTrialsRecorded", 0),
                averageScorePercent = obj.optInt("averageScorePercent", 0)
            )
        } catch (e: Exception) {
            null
        }
    }

    fun saveStudentProfile(profile: StudentProfile) {
        val obj = JSONObject()
        obj.put("fullName", profile.fullName.trim())
        obj.put("gradeClass", profile.gradeClass)
        obj.put("rollNumber", profile.rollNumber.trim())
        obj.put("schoolName", profile.schoolName.trim())
        obj.put("role", if (profile.role.equals("Teacher", ignoreCase = true)) "Teacher" else "Student")
        obj.put("phoneNumber", profile.phoneNumber.trim())
        obj.put("email", profile.email.trim())
        obj.put("isVerified", profile.isVerified)
        obj.put("totalTrialsRecorded", profile.totalTrialsRecorded)
        obj.put("averageScorePercent", profile.averageScorePercent)

        val compArr = JSONArray()
        profile.completedExperimentIds.forEach { compArr.put(it) }
        obj.put("completedIds", compArr)

        prefs.edit().putString("student_profile", obj.toString()).apply()
    }

    fun clearProfile() {
        prefs.edit().remove("student_profile").apply()
    }

    // Observation Rows for an Experiment
    fun getObservationRows(experimentId: String): List<ObservationRow> {
        val jsonStr = prefs.getString("obs_$experimentId", null) ?: return emptyList()
        return try {
            val list = mutableListOf<ObservationRow>()
            val arr = JSONArray(jsonStr)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(
                    ObservationRow(
                        trialNumber = o.getInt("trialNumber"),
                        val1 = o.getDouble("val1"),
                        val2 = o.getDouble("val2"),
                        val3 = o.getDouble("val3"),
                        label1 = o.optString("label1", "X"),
                        label2 = o.optString("label2", "Y"),
                        label3 = o.optString("label3", "Result")
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveObservationRows(experimentId: String, rows: List<ObservationRow>) {
        val arr = JSONArray()
        rows.forEach { row ->
            val o = JSONObject()
            o.put("trialNumber", row.trialNumber)
            o.put("val1", row.val1)
            o.put("val2", row.val2)
            o.put("val3", row.val3)
            o.put("label1", row.label1)
            o.put("label2", row.label2)
            o.put("label3", row.label3)
            arr.put(o)
        }
        prefs.edit().putString("obs_$experimentId", arr.toString()).apply()
    }

    // Feedback Tickets
    fun getFeedbackTickets(): List<FeedbackTicket> {
        val jsonStr = prefs.getString("feedback_tickets", null) ?: return emptyList()
        return try {
            val list = mutableListOf<FeedbackTicket>()
            val arr = JSONArray(jsonStr)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(
                    FeedbackTicket(
                        id = o.getString("id"),
                        experimentTitle = o.getString("experimentTitle"),
                        category = o.getString("category"),
                        severity = o.getString("severity"),
                        description = o.getString("description"),
                        timestamp = o.getString("timestamp"),
                        status = o.optString("status", "Under Review")
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveFeedbackTickets(tickets: List<FeedbackTicket>) {
        val arr = JSONArray()
        tickets.forEach { t ->
            val o = JSONObject()
            o.put("id", t.id)
            o.put("experimentTitle", t.experimentTitle)
            o.put("category", t.category)
            o.put("severity", t.severity)
            o.put("description", t.description)
            o.put("timestamp", t.timestamp)
            o.put("status", t.status)
            arr.put(o)
        }
        prefs.edit().putString("feedback_tickets", arr.toString()).apply()
    }

    // Teacher Posted Announcements
    fun getTeacherAnnouncements(): List<NotificationItem> {
        val jsonStr = prefs.getString("teacher_announcements", null) ?: return emptyList()
        return try {
            val list = mutableListOf<NotificationItem>()
            val arr = JSONArray(jsonStr)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(
                    NotificationItem(
                        id = o.getString("id"),
                        titleEn = o.getString("titleEn"),
                        titleKn = o.getString("titleKn"),
                        bodyEn = o.getString("bodyEn"),
                        bodyKn = o.getString("bodyKn"),
                        timeAgo = o.optString("timeAgo", "Just now"),
                        isRead = o.optBoolean("isRead", false),
                        tag = o.optString("tag", "Teacher Notice")
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveTeacherAnnouncements(items: List<NotificationItem>) {
        val arr = JSONArray()
        items.forEach { n ->
            val o = JSONObject()
            o.put("id", n.id)
            o.put("titleEn", n.titleEn)
            o.put("titleKn", n.titleKn)
            o.put("bodyEn", n.bodyEn)
            o.put("bodyKn", n.bodyKn)
            o.put("timeAgo", n.timeAgo)
            o.put("isRead", n.isRead)
            o.put("tag", n.tag)
            arr.put(o)
        }
        prefs.edit().putString("teacher_announcements", arr.toString()).apply()
    }
}
