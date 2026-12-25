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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAvailableSWInstancesResponse extends AbstractModel {

    /**
    * CVM实例与TI配置项信息
    */
    @SerializedName("Instances")
    @Expose
    private CVMInstanceWithSpec [] Instances;

    /**
    * 下一页分页的Marker
    */
    @SerializedName("Marker")
    @Expose
    private String Marker;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get CVM实例与TI配置项信息 
     * @return Instances CVM实例与TI配置项信息
     */
    public CVMInstanceWithSpec [] getInstances() {
        return this.Instances;
    }

    /**
     * Set CVM实例与TI配置项信息
     * @param Instances CVM实例与TI配置项信息
     */
    public void setInstances(CVMInstanceWithSpec [] Instances) {
        this.Instances = Instances;
    }

    /**
     * Get 下一页分页的Marker 
     * @return Marker 下一页分页的Marker
     */
    public String getMarker() {
        return this.Marker;
    }

    /**
     * Set 下一页分页的Marker
     * @param Marker 下一页分页的Marker
     */
    public void setMarker(String Marker) {
        this.Marker = Marker;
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

    public DescribeAvailableSWInstancesResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAvailableSWInstancesResponse(DescribeAvailableSWInstancesResponse source) {
        if (source.Instances != null) {
            this.Instances = new CVMInstanceWithSpec[source.Instances.length];
            for (int i = 0; i < source.Instances.length; i++) {
                this.Instances[i] = new CVMInstanceWithSpec(source.Instances[i]);
            }
        }
        if (source.Marker != null) {
            this.Marker = new String(source.Marker);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Instances.", this.Instances);
        this.setParamSimple(map, prefix + "Marker", this.Marker);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

