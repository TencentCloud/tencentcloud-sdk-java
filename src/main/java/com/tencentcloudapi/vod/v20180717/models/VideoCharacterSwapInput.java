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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class VideoCharacterSwapInput extends AbstractModel {

    /**
    * <p>需编辑的输入视频 URL。</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * <p>新角色图片 URL。</p>
    */
    @SerializedName("CharacterUrl")
    @Expose
    private String CharacterUrl;

    /**
    * <p>视频任务重建任务输出配置。</p>
    */
    @SerializedName("OutputConfig")
    @Expose
    private VideoCharacterSwapOutputConfig OutputConfig;

    /**
     * Get <p>需编辑的输入视频 URL。</p> 
     * @return Url <p>需编辑的输入视频 URL。</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>需编辑的输入视频 URL。</p>
     * @param Url <p>需编辑的输入视频 URL。</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get <p>新角色图片 URL。</p> 
     * @return CharacterUrl <p>新角色图片 URL。</p>
     */
    public String getCharacterUrl() {
        return this.CharacterUrl;
    }

    /**
     * Set <p>新角色图片 URL。</p>
     * @param CharacterUrl <p>新角色图片 URL。</p>
     */
    public void setCharacterUrl(String CharacterUrl) {
        this.CharacterUrl = CharacterUrl;
    }

    /**
     * Get <p>视频任务重建任务输出配置。</p> 
     * @return OutputConfig <p>视频任务重建任务输出配置。</p>
     */
    public VideoCharacterSwapOutputConfig getOutputConfig() {
        return this.OutputConfig;
    }

    /**
     * Set <p>视频任务重建任务输出配置。</p>
     * @param OutputConfig <p>视频任务重建任务输出配置。</p>
     */
    public void setOutputConfig(VideoCharacterSwapOutputConfig OutputConfig) {
        this.OutputConfig = OutputConfig;
    }

    public VideoCharacterSwapInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VideoCharacterSwapInput(VideoCharacterSwapInput source) {
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.CharacterUrl != null) {
            this.CharacterUrl = new String(source.CharacterUrl);
        }
        if (source.OutputConfig != null) {
            this.OutputConfig = new VideoCharacterSwapOutputConfig(source.OutputConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamSimple(map, prefix + "CharacterUrl", this.CharacterUrl);
        this.setParamObj(map, prefix + "OutputConfig.", this.OutputConfig);

    }
}

