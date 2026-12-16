package com.calude.examples.Test;

import java.io.IO;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;



public class ApiKeyCall {

	public static void main(String[] args) {
		AnthropicClient client = AnthropicOkHttpClient.fromEnv();
		MessageCreateParams params = MessageCreateParams.builder()
				.maxTokens(1024L)
				.addUserMessage("Hello, Claude")
				.model(Model.CLAUDE_HAIKU_4_5)
				.build();
		Message message = client.messages().create(params);
		IO.print(message.content());
	}

}
