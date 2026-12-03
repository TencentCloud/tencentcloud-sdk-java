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
package com.tencentcloudapi.trabbit.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RabbitMQServerlessAccessInfo extends AbstractModel {

    /**
    * <p>公网域名</p>
    */
    @SerializedName("PublicAccessEndpoint")
    @Expose
    private String PublicAccessEndpoint;

    /**
    * <p>公网状态</p>
    */
    @SerializedName("PublicDataStreamStatus")
    @Expose
    private String PublicDataStreamStatus;

    /**
    * <p>公网CLB实例ID</p>
    */
    @SerializedName("PublicClbId")
    @Expose
    private String PublicClbId;

    /**
    * <p>tls端口绑定的clb</p>
    */
    @SerializedName("TlsPublicClbId")
    @Expose
    private String TlsPublicClbId;

    /**
    * <p>tls公网接入点</p>
    */
    @SerializedName("TlsPublicAccessEndpoint")
    @Expose
    private String TlsPublicAccessEndpoint;

    /**
    * <p>tls公网接入点状态</p>
    */
    @SerializedName("TlsPublicDataStreamStatus")
    @Expose
    private String TlsPublicDataStreamStatus;

    /**
     * Get <p>公网域名</p> 
     * @return PublicAccessEndpoint <p>公网域名</p>
     */
    public String getPublicAccessEndpoint() {
        return this.PublicAccessEndpoint;
    }

    /**
     * Set <p>公网域名</p>
     * @param PublicAccessEndpoint <p>公网域名</p>
     */
    public void setPublicAccessEndpoint(String PublicAccessEndpoint) {
        this.PublicAccessEndpoint = PublicAccessEndpoint;
    }

    /**
     * Get <p>公网状态</p> 
     * @return PublicDataStreamStatus <p>公网状态</p>
     */
    public String getPublicDataStreamStatus() {
        return this.PublicDataStreamStatus;
    }

    /**
     * Set <p>公网状态</p>
     * @param PublicDataStreamStatus <p>公网状态</p>
     */
    public void setPublicDataStreamStatus(String PublicDataStreamStatus) {
        this.PublicDataStreamStatus = PublicDataStreamStatus;
    }

    /**
     * Get <p>公网CLB实例ID</p> 
     * @return PublicClbId <p>公网CLB实例ID</p>
     */
    public String getPublicClbId() {
        return this.PublicClbId;
    }

    /**
     * Set <p>公网CLB实例ID</p>
     * @param PublicClbId <p>公网CLB实例ID</p>
     */
    public void setPublicClbId(String PublicClbId) {
        this.PublicClbId = PublicClbId;
    }

    /**
     * Get <p>tls端口绑定的clb</p> 
     * @return TlsPublicClbId <p>tls端口绑定的clb</p>
     */
    public String getTlsPublicClbId() {
        return this.TlsPublicClbId;
    }

    /**
     * Set <p>tls端口绑定的clb</p>
     * @param TlsPublicClbId <p>tls端口绑定的clb</p>
     */
    public void setTlsPublicClbId(String TlsPublicClbId) {
        this.TlsPublicClbId = TlsPublicClbId;
    }

    /**
     * Get <p>tls公网接入点</p> 
     * @return TlsPublicAccessEndpoint <p>tls公网接入点</p>
     */
    public String getTlsPublicAccessEndpoint() {
        return this.TlsPublicAccessEndpoint;
    }

    /**
     * Set <p>tls公网接入点</p>
     * @param TlsPublicAccessEndpoint <p>tls公网接入点</p>
     */
    public void setTlsPublicAccessEndpoint(String TlsPublicAccessEndpoint) {
        this.TlsPublicAccessEndpoint = TlsPublicAccessEndpoint;
    }

    /**
     * Get <p>tls公网接入点状态</p> 
     * @return TlsPublicDataStreamStatus <p>tls公网接入点状态</p>
     */
    public String getTlsPublicDataStreamStatus() {
        return this.TlsPublicDataStreamStatus;
    }

    /**
     * Set <p>tls公网接入点状态</p>
     * @param TlsPublicDataStreamStatus <p>tls公网接入点状态</p>
     */
    public void setTlsPublicDataStreamStatus(String TlsPublicDataStreamStatus) {
        this.TlsPublicDataStreamStatus = TlsPublicDataStreamStatus;
    }

    public RabbitMQServerlessAccessInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RabbitMQServerlessAccessInfo(RabbitMQServerlessAccessInfo source) {
        if (source.PublicAccessEndpoint != null) {
            this.PublicAccessEndpoint = new String(source.PublicAccessEndpoint);
        }
        if (source.PublicDataStreamStatus != null) {
            this.PublicDataStreamStatus = new String(source.PublicDataStreamStatus);
        }
        if (source.PublicClbId != null) {
            this.PublicClbId = new String(source.PublicClbId);
        }
        if (source.TlsPublicClbId != null) {
            this.TlsPublicClbId = new String(source.TlsPublicClbId);
        }
        if (source.TlsPublicAccessEndpoint != null) {
            this.TlsPublicAccessEndpoint = new String(source.TlsPublicAccessEndpoint);
        }
        if (source.TlsPublicDataStreamStatus != null) {
            this.TlsPublicDataStreamStatus = new String(source.TlsPublicDataStreamStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PublicAccessEndpoint", this.PublicAccessEndpoint);
        this.setParamSimple(map, prefix + "PublicDataStreamStatus", this.PublicDataStreamStatus);
        this.setParamSimple(map, prefix + "PublicClbId", this.PublicClbId);
        this.setParamSimple(map, prefix + "TlsPublicClbId", this.TlsPublicClbId);
        this.setParamSimple(map, prefix + "TlsPublicAccessEndpoint", this.TlsPublicAccessEndpoint);
        this.setParamSimple(map, prefix + "TlsPublicDataStreamStatus", this.TlsPublicDataStreamStatus);

    }
}

