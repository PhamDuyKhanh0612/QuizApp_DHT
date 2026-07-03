/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dht.utils;

import com.dht.services.CategoryServices;
import com.dht.services.LevelServices;
import com.dht.services.questions.QuestionServices;
import com.dht.services.questions.UpdateQuestion;

/**
 *
 * @author admin
 */
public class Configs {

    public static final CategoryServices s = new CategoryServices();
    public static final QuestionServices s2 = new QuestionServices();
    public static final LevelServices s3 = new LevelServices();
    public static final UpdateQuestion uQuestionService = new UpdateQuestion();
}
