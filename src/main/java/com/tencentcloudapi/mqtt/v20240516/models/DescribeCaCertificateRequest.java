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
package com.tencentcloudapi.mqtt.v20240516.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCaCertificateRequest extends AbstractModel {

    /**
    * <p>CA证书的ID号，可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">DescribeCaCertificates</a>接口、控制台、证书文件中获得。</p>
    */
    @SerializedName("CaSn")
    @Expose
    private String CaSn;

    /**
    * <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
     * Get <p>CA证书的ID号，可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">DescribeCaCertificates</a>接口、控制台、证书文件中获得。</p> 
     * @return CaSn <p>CA证书的ID号，可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">DescribeCaCertificates</a>接口、控制台、证书文件中获得。</p>
     */
    public String getCaSn() {
        return this.CaSn;
    }

    /**
     * Set <p>CA证书的ID号，可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">DescribeCaCertificates</a>接口、控制台、证书文件中获得。</p>
     * @param CaSn <p>CA证书的ID号，可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">DescribeCaCertificates</a>接口、控制台、证书文件中获得。</p>
     */
    public void setCaSn(String CaSn) {
        this.CaSn = CaSn;
    }

    /**
     * Get <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p> 
     * @return InstanceId <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     * @param InstanceId <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    public DescribeCaCertificateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCaCertificateRequest(DescribeCaCertificateRequest source) {
        if (source.CaSn != null) {
            this.CaSn = new String(source.CaSn);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CaSn", this.CaSn);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);

    }
}

