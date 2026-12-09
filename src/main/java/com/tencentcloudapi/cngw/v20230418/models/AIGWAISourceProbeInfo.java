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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWAISourceProbeInfo extends AbstractModel {

    /**
    * <p>探测到的数据库服务端版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>本次探测的连接耗时（毫秒）</p>
    */
    @SerializedName("LatencyMs")
    @Expose
    private Long LatencyMs;

    /**
     * Get <p>探测到的数据库服务端版本</p> 
     * @return Version <p>探测到的数据库服务端版本</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>探测到的数据库服务端版本</p>
     * @param Version <p>探测到的数据库服务端版本</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>本次探测的连接耗时（毫秒）</p> 
     * @return LatencyMs <p>本次探测的连接耗时（毫秒）</p>
     */
    public Long getLatencyMs() {
        return this.LatencyMs;
    }

    /**
     * Set <p>本次探测的连接耗时（毫秒）</p>
     * @param LatencyMs <p>本次探测的连接耗时（毫秒）</p>
     */
    public void setLatencyMs(Long LatencyMs) {
        this.LatencyMs = LatencyMs;
    }

    public AIGWAISourceProbeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAISourceProbeInfo(AIGWAISourceProbeInfo source) {
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.LatencyMs != null) {
            this.LatencyMs = new Long(source.LatencyMs);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "LatencyMs", this.LatencyMs);

    }
}

