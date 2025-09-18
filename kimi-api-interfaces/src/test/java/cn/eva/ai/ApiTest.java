package cn.eva.ai;

import org.apache.http.HttpStatus;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.junit.Test;

import java.io.IOException;

public class ApiTest {

    @Test
    public void query_unanswered_questions() throws IOException {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        HttpGet get = new HttpGet("https://api.zsxq.com/v2/groups/28885518425541/topics?scope=all&count=20");
        get.addHeader("cookie",
                "sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%22812254412414242%22%2C%22first_id%22%3A%221980836cbad2fea-0ae0412d28f22a-17525636-1484784-1980836cbae418%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTk4MDgzNmNiYWQyZmVhLTBhZTA0MTJkMjhmMjJhLTE3NTI1NjM2LTE0ODQ3ODQtMTk4MDgzNmNiYWU0MTgiLCIkaWRlbnRpdHlfbG9naW5faWQiOiI4MTIyNTQ0MTI0MTQyNDIifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%22812254412414242%22%7D%2C%22%24device_id%22%3A%221989d63b64d1e73-0c6ae519c68c9b8-16525636-1484784-1989d63b64e379e%22%7D; zsxq_access_token=40AE3429-77E0-47AC-862E-C8C4FF875203_56A76E67400C2408; abtest_env=product");
        get.addHeader("Content-Type","application/json; charset=UTF-8");

        CloseableHttpResponse response = httpClient.execute(get);
        if (response.getStatusLine().getStatusCode() != HttpStatus.SC_OK) {
            String res = EntityUtils.toString(response.getEntity());
            System.out.println(res);
        }else {
            System.out.println(response.getStatusLine().getStatusCode());
        }
    }



    @Test
    public void answer() throws IOException {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();

        HttpPost post = new HttpPost("https://api.zsxq.com/v2/topics/4842481244111448/comments");
        post.addHeader("cookie","\n" +
                "sensorsdata2015jssdkcross=%7B%22distinct_id%22%3A%22812254412414242%22%2C%22first_id%22%3A%221980836cbad2fea-0ae0412d28f22a-17525636-1484784-1980836cbae418%22%2C%22props%22%3A%7B%22%24latest_traffic_source_type%22%3A%22%E7%9B%B4%E6%8E%A5%E6%B5%81%E9%87%8F%22%2C%22%24latest_search_keyword%22%3A%22%E6%9C%AA%E5%8F%96%E5%88%B0%E5%80%BC_%E7%9B%B4%E6%8E%A5%E6%89%93%E5%BC%80%22%2C%22%24latest_referrer%22%3A%22%22%7D%2C%22identities%22%3A%22eyIkaWRlbnRpdHlfY29va2llX2lkIjoiMTk4MDgzNmNiYWQyZmVhLTBhZTA0MTJkMjhmMjJhLTE3NTI1NjM2LTE0ODQ3ODQtMTk4MDgzNmNiYWU0MTgiLCIkaWRlbnRpdHlfbG9naW5faWQiOiI4MTIyNTQ0MTI0MTQyNDIifQ%3D%3D%22%2C%22history_login_id%22%3A%7B%22name%22%3A%22%24identity_login_id%22%2C%22value%22%3A%22812254412414242%22%7D%2C%22%24device_id%22%3A%221989d63b64d1e73-0c6ae519c68c9b8-16525636-1484784-1989d63b64e379e%22%7D; zsxq_access_token=40AE3429-77E0-47AC-862E-C8C4FF875203_56A76E67400C2408; abtest_env=product");

        post.addHeader("Content-Type","application/json; charset=UTF-8");

        String paramJson = "{\"req_data\":{\"text\":\"zheyangxuan\\n\",\"image_ids\":[],\"mentioned_user_ids\":[]}}";
        StringEntity stringEntity = new StringEntity(paramJson, ContentType.create("text/json", "utf-8"));

        post.setEntity(stringEntity);

        CloseableHttpResponse response = httpClient.execute(post);
        if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
            String res = EntityUtils.toString(response.getEntity());
            System.out.println(res);
        }else {
            System.out.println(response.getStatusLine().getStatusCode());
        }
    }
}
