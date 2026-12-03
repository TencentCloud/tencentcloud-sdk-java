/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelCapability extends AbstractModel {

    /**
    * <p>能力标识。</p><p>枚举值：</p><ul><li>DeepThink： 深度思考</li><li>StructOutput： 结构化输出</li><li>WebSearch： 联网搜索</li><li>FunctionCall： Function Calling</li><li>InputText： 文本输入</li><li>InputImage： 图片输入</li><li>InputVideo： 视频输入</li><li>InputAudio： 音频输入</li><li>Input3DModelFile： 3D模型文件输入</li><li>InputFile： 文件输入</li><li>OutputText： 文本输出</li><li>OutputImage： 图片输出</li><li>OutputVideo： 视频输出</li><li>OutputAudio： 音频输出</li><li>Output3DModelFile： 3D模型文件输出</li><li>CompletionsAPI： Completions API</li><li>AnthropicAPI： Anthropic API</li><li>ResponsesAPI： Response API</li></ul>
    */
    @SerializedName("CapabilityName")
    @Expose
    private String CapabilityName;

    /**
    * <p>能力值。</p><p>枚举值：</p><ul><li>true： 支持</li></ul>
    */
    @SerializedName("CapabilityValue")
    @Expose
    private String CapabilityValue;

    /**
    * <p>能力显示名称。</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>能力描述。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>能力标识。</p><p>枚举值：</p><ul><li>DeepThink： 深度思考</li><li>StructOutput： 结构化输出</li><li>WebSearch： 联网搜索</li><li>FunctionCall： Function Calling</li><li>InputText： 文本输入</li><li>InputImage： 图片输入</li><li>InputVideo： 视频输入</li><li>InputAudio： 音频输入</li><li>Input3DModelFile： 3D模型文件输入</li><li>InputFile： 文件输入</li><li>OutputText： 文本输出</li><li>OutputImage： 图片输出</li><li>OutputVideo： 视频输出</li><li>OutputAudio： 音频输出</li><li>Output3DModelFile： 3D模型文件输出</li><li>CompletionsAPI： Completions API</li><li>AnthropicAPI： Anthropic API</li><li>ResponsesAPI： Response API</li></ul> 
     * @return CapabilityName <p>能力标识。</p><p>枚举值：</p><ul><li>DeepThink： 深度思考</li><li>StructOutput： 结构化输出</li><li>WebSearch： 联网搜索</li><li>FunctionCall： Function Calling</li><li>InputText： 文本输入</li><li>InputImage： 图片输入</li><li>InputVideo： 视频输入</li><li>InputAudio： 音频输入</li><li>Input3DModelFile： 3D模型文件输入</li><li>InputFile： 文件输入</li><li>OutputText： 文本输出</li><li>OutputImage： 图片输出</li><li>OutputVideo： 视频输出</li><li>OutputAudio： 音频输出</li><li>Output3DModelFile： 3D模型文件输出</li><li>CompletionsAPI： Completions API</li><li>AnthropicAPI： Anthropic API</li><li>ResponsesAPI： Response API</li></ul>
     */
    public String getCapabilityName() {
        return this.CapabilityName;
    }

    /**
     * Set <p>能力标识。</p><p>枚举值：</p><ul><li>DeepThink： 深度思考</li><li>StructOutput： 结构化输出</li><li>WebSearch： 联网搜索</li><li>FunctionCall： Function Calling</li><li>InputText： 文本输入</li><li>InputImage： 图片输入</li><li>InputVideo： 视频输入</li><li>InputAudio： 音频输入</li><li>Input3DModelFile： 3D模型文件输入</li><li>InputFile： 文件输入</li><li>OutputText： 文本输出</li><li>OutputImage： 图片输出</li><li>OutputVideo： 视频输出</li><li>OutputAudio： 音频输出</li><li>Output3DModelFile： 3D模型文件输出</li><li>CompletionsAPI： Completions API</li><li>AnthropicAPI： Anthropic API</li><li>ResponsesAPI： Response API</li></ul>
     * @param CapabilityName <p>能力标识。</p><p>枚举值：</p><ul><li>DeepThink： 深度思考</li><li>StructOutput： 结构化输出</li><li>WebSearch： 联网搜索</li><li>FunctionCall： Function Calling</li><li>InputText： 文本输入</li><li>InputImage： 图片输入</li><li>InputVideo： 视频输入</li><li>InputAudio： 音频输入</li><li>Input3DModelFile： 3D模型文件输入</li><li>InputFile： 文件输入</li><li>OutputText： 文本输出</li><li>OutputImage： 图片输出</li><li>OutputVideo： 视频输出</li><li>OutputAudio： 音频输出</li><li>Output3DModelFile： 3D模型文件输出</li><li>CompletionsAPI： Completions API</li><li>AnthropicAPI： Anthropic API</li><li>ResponsesAPI： Response API</li></ul>
     */
    public void setCapabilityName(String CapabilityName) {
        this.CapabilityName = CapabilityName;
    }

    /**
     * Get <p>能力值。</p><p>枚举值：</p><ul><li>true： 支持</li></ul> 
     * @return CapabilityValue <p>能力值。</p><p>枚举值：</p><ul><li>true： 支持</li></ul>
     */
    public String getCapabilityValue() {
        return this.CapabilityValue;
    }

    /**
     * Set <p>能力值。</p><p>枚举值：</p><ul><li>true： 支持</li></ul>
     * @param CapabilityValue <p>能力值。</p><p>枚举值：</p><ul><li>true： 支持</li></ul>
     */
    public void setCapabilityValue(String CapabilityValue) {
        this.CapabilityValue = CapabilityValue;
    }

    /**
     * Get <p>能力显示名称。</p> 
     * @return DisplayName <p>能力显示名称。</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>能力显示名称。</p>
     * @param DisplayName <p>能力显示名称。</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>能力描述。</p> 
     * @return Description <p>能力描述。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>能力描述。</p>
     * @param Description <p>能力描述。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public ModelCapability() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelCapability(ModelCapability source) {
        if (source.CapabilityName != null) {
            this.CapabilityName = new String(source.CapabilityName);
        }
        if (source.CapabilityValue != null) {
            this.CapabilityValue = new String(source.CapabilityValue);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CapabilityName", this.CapabilityName);
        this.setParamSimple(map, prefix + "CapabilityValue", this.CapabilityValue);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

