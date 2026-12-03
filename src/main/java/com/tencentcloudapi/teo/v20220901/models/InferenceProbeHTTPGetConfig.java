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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InferenceProbeHTTPGetConfig extends AbstractModel {

    /**
    * <p>HTTP 探测路径。</p><p>参数格式：必须以 <code>/</code> 开头，最大长度 256 个字符。</p><p>默认值：<code>/health</code></p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>HTTP 探测端口。</p><p>若不填充或填充 <code>0</code> 时，则跟随服务 <code>ListenPort</code>；若填充，端口有效取值范围：<code>[1024, 9999]</code>。</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
     * Get <p>HTTP 探测路径。</p><p>参数格式：必须以 <code>/</code> 开头，最大长度 256 个字符。</p><p>默认值：<code>/health</code></p> 
     * @return Path <p>HTTP 探测路径。</p><p>参数格式：必须以 <code>/</code> 开头，最大长度 256 个字符。</p><p>默认值：<code>/health</code></p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>HTTP 探测路径。</p><p>参数格式：必须以 <code>/</code> 开头，最大长度 256 个字符。</p><p>默认值：<code>/health</code></p>
     * @param Path <p>HTTP 探测路径。</p><p>参数格式：必须以 <code>/</code> 开头，最大长度 256 个字符。</p><p>默认值：<code>/health</code></p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>HTTP 探测端口。</p><p>若不填充或填充 <code>0</code> 时，则跟随服务 <code>ListenPort</code>；若填充，端口有效取值范围：<code>[1024, 9999]</code>。</p> 
     * @return Port <p>HTTP 探测端口。</p><p>若不填充或填充 <code>0</code> 时，则跟随服务 <code>ListenPort</code>；若填充，端口有效取值范围：<code>[1024, 9999]</code>。</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>HTTP 探测端口。</p><p>若不填充或填充 <code>0</code> 时，则跟随服务 <code>ListenPort</code>；若填充，端口有效取值范围：<code>[1024, 9999]</code>。</p>
     * @param Port <p>HTTP 探测端口。</p><p>若不填充或填充 <code>0</code> 时，则跟随服务 <code>ListenPort</code>；若填充，端口有效取值范围：<code>[1024, 9999]</code>。</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    public InferenceProbeHTTPGetConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceProbeHTTPGetConfig(InferenceProbeHTTPGetConfig source) {
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Port", this.Port);

    }
}

