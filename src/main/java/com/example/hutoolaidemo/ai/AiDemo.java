package com.example.hutoolaidemo.ai;

import cn.hutool.ai.AIUtil;
import cn.hutool.ai.ModelName;
import cn.hutool.ai.core.AIConfigBuilder;
import cn.hutool.ai.core.Message;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONUtil;

import java.util.Date;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.ArrayList;
import java.util.List;

public class AiDemo {
    public static void main(String[] args) {
        // 加载.env文件
        Dotenv dotenv = Dotenv.load();
        String key = dotenv.get("API_KEY");

        final List<Message> messages = new ArrayList<>();
        messages.add(new Message("system","你是Hutool AI，一个由Hutool提供的AI模型。"));
        messages.add(new Message("user","Hutool最核心的内容有哪些？"));
        final String chat = AIUtil.chat(new AIConfigBuilder(ModelName.HUTOOL.getValue())
                .setApiKey(key)
                .build(), messages);
        // 提取 content 内容
        String content = JSONUtil.parseObj(chat)
                .getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getStr("content");
        
        // 保存为 md 文件，按时间戳命名，放在项目目录的 chat 文件夹
        String projectDir = System.getProperty("user.dir");
        String fileName = projectDir + "/chat/" + DateUtil.format(new Date(), "yyyyMMddHHmmss") + ".md";
        FileUtil.writeUtf8String(content, fileName);
        System.out.println("已保存到 " + fileName);
    }
}
