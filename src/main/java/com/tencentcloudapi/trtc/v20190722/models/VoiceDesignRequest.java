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
package com.tencentcloudapi.trtc.v20190722.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class VoiceDesignRequest extends AbstractModel {

    /**
    * <p>TRTC的SdkAppId</p>
    */
    @SerializedName("SdkAppId")
    @Expose
    private Long SdkAppId;

    /**
    * <p>音色名字</p>
    */
    @SerializedName("VoiceName")
    @Expose
    private String VoiceName;

    /**
    * <p>音色描述</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>试听文本</p>
    */
    @SerializedName("PreviewText")
    @Expose
    private String PreviewText;

    /**
    * <p>音色设计模型，目前仅支持flow_01_ex，请传入flow_01_ex</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>拓展参数</p>
    */
    @SerializedName("ExtraParams")
    @Expose
    private String ExtraParams;

    /**
     * Get <p>TRTC的SdkAppId</p> 
     * @return SdkAppId <p>TRTC的SdkAppId</p>
     */
    public Long getSdkAppId() {
        return this.SdkAppId;
    }

    /**
     * Set <p>TRTC的SdkAppId</p>
     * @param SdkAppId <p>TRTC的SdkAppId</p>
     */
    public void setSdkAppId(Long SdkAppId) {
        this.SdkAppId = SdkAppId;
    }

    /**
     * Get <p>音色名字</p> 
     * @return VoiceName <p>音色名字</p>
     */
    public String getVoiceName() {
        return this.VoiceName;
    }

    /**
     * Set <p>音色名字</p>
     * @param VoiceName <p>音色名字</p>
     */
    public void setVoiceName(String VoiceName) {
        this.VoiceName = VoiceName;
    }

    /**
     * Get <p>音色描述</p> 
     * @return Prompt <p>音色描述</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>音色描述</p>
     * @param Prompt <p>音色描述</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>试听文本</p> 
     * @return PreviewText <p>试听文本</p>
     */
    public String getPreviewText() {
        return this.PreviewText;
    }

    /**
     * Set <p>试听文本</p>
     * @param PreviewText <p>试听文本</p>
     */
    public void setPreviewText(String PreviewText) {
        this.PreviewText = PreviewText;
    }

    /**
     * Get <p>音色设计模型，目前仅支持flow_01_ex，请传入flow_01_ex</p> 
     * @return Model <p>音色设计模型，目前仅支持flow_01_ex，请传入flow_01_ex</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>音色设计模型，目前仅支持flow_01_ex，请传入flow_01_ex</p>
     * @param Model <p>音色设计模型，目前仅支持flow_01_ex，请传入flow_01_ex</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>拓展参数</p> 
     * @return ExtraParams <p>拓展参数</p>
     */
    public String getExtraParams() {
        return this.ExtraParams;
    }

    /**
     * Set <p>拓展参数</p>
     * @param ExtraParams <p>拓展参数</p>
     */
    public void setExtraParams(String ExtraParams) {
        this.ExtraParams = ExtraParams;
    }

    public VoiceDesignRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VoiceDesignRequest(VoiceDesignRequest source) {
        if (source.SdkAppId != null) {
            this.SdkAppId = new Long(source.SdkAppId);
        }
        if (source.VoiceName != null) {
            this.VoiceName = new String(source.VoiceName);
        }
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.PreviewText != null) {
            this.PreviewText = new String(source.PreviewText);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.ExtraParams != null) {
            this.ExtraParams = new String(source.ExtraParams);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SdkAppId", this.SdkAppId);
        this.setParamSimple(map, prefix + "VoiceName", this.VoiceName);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "PreviewText", this.PreviewText);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "ExtraParams", this.ExtraParams);

    }
}

