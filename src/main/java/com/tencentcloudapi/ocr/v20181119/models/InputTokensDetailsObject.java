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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InputTokensDetailsObject extends AbstractModel {

    /**
    * <p>文本输入消耗的 token 数。</p>
    */
    @SerializedName("TextTokens")
    @Expose
    private Long TextTokens;

    /**
    * <p>图片输入消耗的 token 数。</p>
    */
    @SerializedName("ImageTokens")
    @Expose
    private Long ImageTokens;

    /**
    * <p>视频输入消耗的 token 数。</p>
    */
    @SerializedName("VideoTokens")
    @Expose
    private Long VideoTokens;

    /**
     * Get <p>文本输入消耗的 token 数。</p> 
     * @return TextTokens <p>文本输入消耗的 token 数。</p>
     */
    public Long getTextTokens() {
        return this.TextTokens;
    }

    /**
     * Set <p>文本输入消耗的 token 数。</p>
     * @param TextTokens <p>文本输入消耗的 token 数。</p>
     */
    public void setTextTokens(Long TextTokens) {
        this.TextTokens = TextTokens;
    }

    /**
     * Get <p>图片输入消耗的 token 数。</p> 
     * @return ImageTokens <p>图片输入消耗的 token 数。</p>
     */
    public Long getImageTokens() {
        return this.ImageTokens;
    }

    /**
     * Set <p>图片输入消耗的 token 数。</p>
     * @param ImageTokens <p>图片输入消耗的 token 数。</p>
     */
    public void setImageTokens(Long ImageTokens) {
        this.ImageTokens = ImageTokens;
    }

    /**
     * Get <p>视频输入消耗的 token 数。</p> 
     * @return VideoTokens <p>视频输入消耗的 token 数。</p>
     */
    public Long getVideoTokens() {
        return this.VideoTokens;
    }

    /**
     * Set <p>视频输入消耗的 token 数。</p>
     * @param VideoTokens <p>视频输入消耗的 token 数。</p>
     */
    public void setVideoTokens(Long VideoTokens) {
        this.VideoTokens = VideoTokens;
    }

    public InputTokensDetailsObject() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InputTokensDetailsObject(InputTokensDetailsObject source) {
        if (source.TextTokens != null) {
            this.TextTokens = new Long(source.TextTokens);
        }
        if (source.ImageTokens != null) {
            this.ImageTokens = new Long(source.ImageTokens);
        }
        if (source.VideoTokens != null) {
            this.VideoTokens = new Long(source.VideoTokens);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TextTokens", this.TextTokens);
        this.setParamSimple(map, prefix + "ImageTokens", this.ImageTokens);
        this.setParamSimple(map, prefix + "VideoTokens", this.VideoTokens);

    }
}

