package com.chen.chenaiagent.app;

import com.chen.chenaiagent.app.LoveApp;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

@SpringBootTest
@ActiveProfiles("local")
class LoveAppTest {

    @Resource
    private LoveApp loveApp;

    @Test
    void testChat() {
        // 生成一个随机的对话 ID，模拟不同用户
        String chatId = UUID.randomUUID().toString();

        // 第一轮
        String message = "你好，我是chen";
        String answer = loveApp.doChat(message, chatId);
        System.out.println("Answer 1: " + answer);
        Assertions.assertNotNull(answer);

        // 第二轮 (测试记忆)
        message = "我想让另一半更爱我";
        answer = loveApp.doChat(message, chatId);
        System.out.println("Answer 2: " + answer);
        Assertions.assertNotNull(answer);

        // 第三轮 (测试回忆之前的内容)
        message = "我的另一半叫什么来着？刚跟你说过，帮我回忆一下";
        answer = loveApp.doChat(message, chatId);
        System.out.println("Answer 3: " + answer);
        Assertions.assertNotNull(answer);
        Assertions.assertTrue(answer.contains("编程导航"));
    }

    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();

        String message = "你好，我是chen，我想让另一半更爱我，但我不知道该怎么做";
        LoveApp.LoveReport loveReport = loveApp.doChatWithReport(message, chatId);

        System.out.println("报告标题: " + loveReport.title());
        System.out.println("建议列表: " + loveReport.suggestions());

        Assertions.assertNotNull(loveReport);
        Assertions.assertNotNull(loveReport.suggestions());
    }

    @Test
    void doChatWithRag() {
        String chatId = UUID.randomUUID().toString();
        String message = "我已经结婚了，但是婚后关系不太亲密，怎么办？";
        String answer =  loveApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithTools() {

        testMessage("周末想带女朋友去上海约会，推荐几个适合情侣的小众打卡地？");


        testMessage("最近和对象吵架了，看看编程导航网站（codefather.cn）的其他情侣是怎么解决矛盾的？");


        testMessage("直接下载一张适合做手机壁纸的星空情侣图片为文件");


        testMessage("执行 Python3 脚本来生成数据分析报告");


        testMessage("保存我的恋爱档案为文件");


        testMessage("生成一份‘七夕约会计划’PDF，包含餐厅预订、活动流程和礼物清单");
    }

    private void testMessage(String message) {
        String chatId = UUID.randomUUID().toString();
        String answer = loveApp.doChatWithTools(message, chatId);
        Assertions.assertNotNull(answer);
    }

}