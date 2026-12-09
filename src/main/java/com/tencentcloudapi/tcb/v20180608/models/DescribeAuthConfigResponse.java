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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAuthConfigResponse extends AbstractModel {

    /**
    * <p>认证配置对象;敏感字段回读为<strong>**</strong>。字段详见 AuthConfig 数据结构。</p>
    */
    @SerializedName("Config")
    @Expose
    private AuthConfig Config;

    /**
    * <p>当前配置版本号(用于乐观锁)</p>
    */
    @SerializedName("Version")
    @Expose
    private Long Version;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>认证配置对象;敏感字段回读为<strong>**</strong>。字段详见 AuthConfig 数据结构。</p> 
     * @return Config <p>认证配置对象;敏感字段回读为<strong>**</strong>。字段详见 AuthConfig 数据结构。</p>
     */
    public AuthConfig getConfig() {
        return this.Config;
    }

    /**
     * Set <p>认证配置对象;敏感字段回读为<strong>**</strong>。字段详见 AuthConfig 数据结构。</p>
     * @param Config <p>认证配置对象;敏感字段回读为<strong>**</strong>。字段详见 AuthConfig 数据结构。</p>
     */
    public void setConfig(AuthConfig Config) {
        this.Config = Config;
    }

    /**
     * Get <p>当前配置版本号(用于乐观锁)</p> 
     * @return Version <p>当前配置版本号(用于乐观锁)</p>
     */
    public Long getVersion() {
        return this.Version;
    }

    /**
     * Set <p>当前配置版本号(用于乐观锁)</p>
     * @param Version <p>当前配置版本号(用于乐观锁)</p>
     */
    public void setVersion(Long Version) {
        this.Version = Version;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeAuthConfigResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAuthConfigResponse(DescribeAuthConfigResponse source) {
        if (source.Config != null) {
            this.Config = new AuthConfig(source.Config);
        }
        if (source.Version != null) {
            this.Version = new Long(source.Version);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Config.", this.Config);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

