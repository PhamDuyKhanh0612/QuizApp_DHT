/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dht.services.questions;

import com.dht.pojo.Choice;
import com.dht.pojo.Question;
import com.dht.utils.MyConnectionSingleton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author admin
 */
public class UpdateQuestion {

    public void update(Question q, List<Choice> c) throws SQLException {
        Connection conn = MyConnectionSingleton.getInstance().connect();

        conn.setAutoCommit(false);
        
        String sql = "INSERT INTO question(content, category_id, level_id) VALUES(?,?,?)";
        PreparedStatement stm = conn.prepareCall(sql);
        stm.setString(1, q.getContent());
        stm.setInt(2, q.getCategory().getId());
        stm.setInt(3, q.getLevel().getId());
        if (stm.executeUpdate() > 0) {

            ResultSet rs = stm.getGeneratedKeys();//để lấy id dạng tự động  tăng
            if (rs.next()) {
                int id = rs.getInt(1);//số 1 để chỉ dòng đầu tiên của col trong ResultSet bắt đầu tư f1 chứ kp = 0 như mảng
                if (id > 0) {
                    sql = "INSERT INTO choice(content, is_correct, question_id) VALUES(?,?,?)";
                    stm = conn.prepareCall(sql);

                    for (var x : c) {
                        stm.setString(1, x.getContent());
                        stm.setBoolean(2, x.isCorrect());
                        stm.setInt(3, id);
                        stm.executeUpdate();
                    }
                    conn.commit();
                }
            }
        }
    }
}
