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
package com.tencentcloudapi.iss.v20230517.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RecordTimeLine extends AbstractModel {

    /**
    * <p>时间片段开始时间，UTC秒数，例如：1662114146</p>
    */
    @SerializedName("Begin")
    @Expose
    private Long Begin;

    /**
    * <p>时间片段结束时间，UTC秒数，例如：1662114146</p>
    */
    @SerializedName("End")
    @Expose
    private Long End;

    /**
    * <p>对应时间片段的hls播放url</p>
    */
    @SerializedName("HlsUrl")
    @Expose
    private String HlsUrl;

    /**
    * <p>对应时间片段的flv播放url</p>
    */
    @SerializedName("FlvUrl")
    @Expose
    private String FlvUrl;

    /**
     * Get <p>时间片段开始时间，UTC秒数，例如：1662114146</p> 
     * @return Begin <p>时间片段开始时间，UTC秒数，例如：1662114146</p>
     */
    public Long getBegin() {
        return this.Begin;
    }

    /**
     * Set <p>时间片段开始时间，UTC秒数，例如：1662114146</p>
     * @param Begin <p>时间片段开始时间，UTC秒数，例如：1662114146</p>
     */
    public void setBegin(Long Begin) {
        this.Begin = Begin;
    }

    /**
     * Get <p>时间片段结束时间，UTC秒数，例如：1662114146</p> 
     * @return End <p>时间片段结束时间，UTC秒数，例如：1662114146</p>
     */
    public Long getEnd() {
        return this.End;
    }

    /**
     * Set <p>时间片段结束时间，UTC秒数，例如：1662114146</p>
     * @param End <p>时间片段结束时间，UTC秒数，例如：1662114146</p>
     */
    public void setEnd(Long End) {
        this.End = End;
    }

    /**
     * Get <p>对应时间片段的hls播放url</p> 
     * @return HlsUrl <p>对应时间片段的hls播放url</p>
     */
    public String getHlsUrl() {
        return this.HlsUrl;
    }

    /**
     * Set <p>对应时间片段的hls播放url</p>
     * @param HlsUrl <p>对应时间片段的hls播放url</p>
     */
    public void setHlsUrl(String HlsUrl) {
        this.HlsUrl = HlsUrl;
    }

    /**
     * Get <p>对应时间片段的flv播放url</p> 
     * @return FlvUrl <p>对应时间片段的flv播放url</p>
     */
    public String getFlvUrl() {
        return this.FlvUrl;
    }

    /**
     * Set <p>对应时间片段的flv播放url</p>
     * @param FlvUrl <p>对应时间片段的flv播放url</p>
     */
    public void setFlvUrl(String FlvUrl) {
        this.FlvUrl = FlvUrl;
    }

    public RecordTimeLine() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RecordTimeLine(RecordTimeLine source) {
        if (source.Begin != null) {
            this.Begin = new Long(source.Begin);
        }
        if (source.End != null) {
            this.End = new Long(source.End);
        }
        if (source.HlsUrl != null) {
            this.HlsUrl = new String(source.HlsUrl);
        }
        if (source.FlvUrl != null) {
            this.FlvUrl = new String(source.FlvUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Begin", this.Begin);
        this.setParamSimple(map, prefix + "End", this.End);
        this.setParamSimple(map, prefix + "HlsUrl", this.HlsUrl);
        this.setParamSimple(map, prefix + "FlvUrl", this.FlvUrl);

    }
}

