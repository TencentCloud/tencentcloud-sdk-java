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

public class PreviewVoiceItem extends AbstractModel {

    /**
    * <p>音色id</p>
    */
    @SerializedName("VoiceId")
    @Expose
    private String VoiceId;

    /**
    * <p>试听音频url</p>
    */
    @SerializedName("PreviewAudio")
    @Expose
    private String PreviewAudio;

    /**
     * Get <p>音色id</p> 
     * @return VoiceId <p>音色id</p>
     */
    public String getVoiceId() {
        return this.VoiceId;
    }

    /**
     * Set <p>音色id</p>
     * @param VoiceId <p>音色id</p>
     */
    public void setVoiceId(String VoiceId) {
        this.VoiceId = VoiceId;
    }

    /**
     * Get <p>试听音频url</p> 
     * @return PreviewAudio <p>试听音频url</p>
     */
    public String getPreviewAudio() {
        return this.PreviewAudio;
    }

    /**
     * Set <p>试听音频url</p>
     * @param PreviewAudio <p>试听音频url</p>
     */
    public void setPreviewAudio(String PreviewAudio) {
        this.PreviewAudio = PreviewAudio;
    }

    public PreviewVoiceItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PreviewVoiceItem(PreviewVoiceItem source) {
        if (source.VoiceId != null) {
            this.VoiceId = new String(source.VoiceId);
        }
        if (source.PreviewAudio != null) {
            this.PreviewAudio = new String(source.PreviewAudio);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VoiceId", this.VoiceId);
        this.setParamSimple(map, prefix + "PreviewAudio", this.PreviewAudio);

    }
}

