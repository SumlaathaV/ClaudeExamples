package com.calude.examples.Test;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;

public class FirstApiCall {

	public static void main(String[] args) {
		AnthropicClient client = AnthropicOkHttpClient.fromEnv();
		String target = "public int add(int x, int y){ return x-y;}";
		MessageCreateParams createParams = MessageCreateParams.builder()
				.model(Model.CLAUDE_HAIKU_4_5)
				.addUserMessage("Review this method :\n"+ target)
				.maxTokens(1024)
				.system("Review this code for bugs and edge cases")
				.build();
		Message message = client.messages().create(createParams);
		message.content().forEach(
				contentBlock -> contentBlock.text().ifPresent(t -> System.out.println(t.text())));
	}

}