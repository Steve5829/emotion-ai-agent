package com.chen.chenaiagent.tools;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class WebSearchTool {
    private static final String SEARCH_API_URL = "https://www.searchapi.io/api/v1/search";
    private final String apiKey;

    public WebSearchTool(String apiKey) {
        this.apiKey = apiKey;
    }

    // 1. 描述要极其准确，AI 靠这个判断是否用你
    @Tool(description = "搜索百度搜索引擎以获取最新的新闻、百科、博客或实时信息")
    public String searchWeb(
            @ToolParam(description = "搜索关键词，建议简练且具体") String query) {

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("q", query);
        paramMap.put("api_key", apiKey);
        paramMap.put("engine", "baidu");

        try {
            String response = HttpUtil.get(SEARCH_API_URL, paramMap);
            JSONObject jsonObject = JSONUtil.parseObj(response);

            // 2. 教程补充：必须处理 API 返回异常的情况
            if (!jsonObject.containsKey("organic_results")) {
                return "搜索未能返回结果，请尝试更换关键词。";
            }

            JSONArray organicResults = jsonObject.getJSONArray("organic_results");

            // 3. 使用 Stream API 替代 subList，更安全地限制条数
            return organicResults.stream()
                    .limit(5)
                    .map(obj -> {
                        JSONObject item = (JSONObject) obj;
                        // 4. 教程优化思路：只返回 AI 关心的核心字段，节省 Token
                        return String.format("标题:%s, 链接:%s, 摘要:%s",
                                item.getStr("title"), item.getStr("link"), item.getStr("snippet"));
                    })
                    .collect(Collectors.joining("\n---\n"));
        } catch (Exception e) {
            return "网络搜索服务暂时不可用: " + e.getMessage();
        }
    }
}