package com.ylxj.ylxjaiagent.demo.invoke;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

/*
 * 阿里云 灵积大模型 HTTP 调用
 * */
public class HttpAiInvoke {

        public static void main(String[] args) {
            // 从环境变量读取 API Key
            String apiKey = TestApiKey.API_KEY;
            if (apiKey == null || apiKey.isEmpty()) {
                System.err.println("请设置环境变量 DASHSCOPE_API_KEY");
                return;
            }

            // 构建请求体 JSON
            JSONObject requestBody = JSONUtil.createObj()
                    .set("model", "qwen-plus")
                    .set("input", JSONUtil.createObj()
                            .set("messages", JSONUtil.createArray()
                                    .put(JSONUtil.createObj()
                                            .set("role", "system")
                                            .set("content", "You are a helpful assistant."))
                                    .put(JSONUtil.createObj()
                                            .set("role", "user")
                                            .set("content", "你是谁？"))))
                    .set("parameters", JSONUtil.createObj()
                            .set("result_format", "message"));

            // 发送 POST 请求
            try (HttpResponse response = HttpRequest.post("https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation")
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .body(requestBody.toString())
                    .execute()) {

                if (response.isOk()) {
                    // 打印返回的 JSON 字符串
                    System.out.println(response.body());
                    // 如果需要解析为 JSON 对象进一步处理，可使用：
                    // JSONObject result = JSONUtil.parseObj(response.body());
                    // System.out.println(result.getByPath("output.choices[0].message.content"));
                } else {
                    System.err.println("请求失败，状态码：" + response.getStatus());
                    System.err.println("响应内容：" + response.body());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

