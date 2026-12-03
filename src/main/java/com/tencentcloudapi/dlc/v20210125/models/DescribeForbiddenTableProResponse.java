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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeForbiddenTableProResponse extends AbstractModel {

    /**
    * <p>被禁用的表属性列表，该列表的属性不可进行增删改操作</p>
    */
    @SerializedName("ForbiddenTableProperties")
    @Expose
    private String [] ForbiddenTableProperties;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>被禁用的表属性列表，该列表的属性不可进行增删改操作</p> 
     * @return ForbiddenTableProperties <p>被禁用的表属性列表，该列表的属性不可进行增删改操作</p>
     */
    public String [] getForbiddenTableProperties() {
        return this.ForbiddenTableProperties;
    }

    /**
     * Set <p>被禁用的表属性列表，该列表的属性不可进行增删改操作</p>
     * @param ForbiddenTableProperties <p>被禁用的表属性列表，该列表的属性不可进行增删改操作</p>
     */
    public void setForbiddenTableProperties(String [] ForbiddenTableProperties) {
        this.ForbiddenTableProperties = ForbiddenTableProperties;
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

    public DescribeForbiddenTableProResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeForbiddenTableProResponse(DescribeForbiddenTableProResponse source) {
        if (source.ForbiddenTableProperties != null) {
            this.ForbiddenTableProperties = new String[source.ForbiddenTableProperties.length];
            for (int i = 0; i < source.ForbiddenTableProperties.length; i++) {
                this.ForbiddenTableProperties[i] = new String(source.ForbiddenTableProperties[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "ForbiddenTableProperties.", this.ForbiddenTableProperties);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

