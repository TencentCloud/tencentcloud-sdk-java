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

public class VideoFaceSwapInput extends AbstractModel {

    /**
    * <p>需编辑的输入视频 URL。</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * <p>需编辑的人物。</p>
    */
    @SerializedName("Persons")
    @Expose
    private FaceSwapPerson [] Persons;

    /**
    * <p>视频形象重建任务输出配置。</p>
    */
    @SerializedName("OutputConfig")
    @Expose
    private VideoFaceSwapOutputConfig OutputConfig;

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
     * Get <p>需编辑的人物。</p> 
     * @return Persons <p>需编辑的人物。</p>
     */
    public FaceSwapPerson [] getPersons() {
        return this.Persons;
    }

    /**
     * Set <p>需编辑的人物。</p>
     * @param Persons <p>需编辑的人物。</p>
     */
    public void setPersons(FaceSwapPerson [] Persons) {
        this.Persons = Persons;
    }

    /**
     * Get <p>视频形象重建任务输出配置。</p> 
     * @return OutputConfig <p>视频形象重建任务输出配置。</p>
     */
    public VideoFaceSwapOutputConfig getOutputConfig() {
        return this.OutputConfig;
    }

    /**
     * Set <p>视频形象重建任务输出配置。</p>
     * @param OutputConfig <p>视频形象重建任务输出配置。</p>
     */
    public void setOutputConfig(VideoFaceSwapOutputConfig OutputConfig) {
        this.OutputConfig = OutputConfig;
    }

    public VideoFaceSwapInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VideoFaceSwapInput(VideoFaceSwapInput source) {
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.Persons != null) {
            this.Persons = new FaceSwapPerson[source.Persons.length];
            for (int i = 0; i < source.Persons.length; i++) {
                this.Persons[i] = new FaceSwapPerson(source.Persons[i]);
            }
        }
        if (source.OutputConfig != null) {
            this.OutputConfig = new VideoFaceSwapOutputConfig(source.OutputConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamArrayObj(map, prefix + "Persons.", this.Persons);
        this.setParamObj(map, prefix + "OutputConfig.", this.OutputConfig);

    }
}

