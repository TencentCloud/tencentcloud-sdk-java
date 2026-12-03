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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAccessCertsRequest extends AbstractModel {

    /**
    * <p>访问凭证描述</p>
    */
    @SerializedName("CertDesc")
    @Expose
    private String CertDesc;

    /**
    * <p>访问凭证ID列表</p>
    */
    @SerializedName("CertIds")
    @Expose
    private String [] CertIds;

    /**
    * <p>起始位置</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>长度</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>访问凭证描述</p> 
     * @return CertDesc <p>访问凭证描述</p>
     */
    public String getCertDesc() {
        return this.CertDesc;
    }

    /**
     * Set <p>访问凭证描述</p>
     * @param CertDesc <p>访问凭证描述</p>
     */
    public void setCertDesc(String CertDesc) {
        this.CertDesc = CertDesc;
    }

    /**
     * Get <p>访问凭证ID列表</p> 
     * @return CertIds <p>访问凭证ID列表</p>
     */
    public String [] getCertIds() {
        return this.CertIds;
    }

    /**
     * Set <p>访问凭证ID列表</p>
     * @param CertIds <p>访问凭证ID列表</p>
     */
    public void setCertIds(String [] CertIds) {
        this.CertIds = CertIds;
    }

    /**
     * Get <p>起始位置</p> 
     * @return Offset <p>起始位置</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>起始位置</p>
     * @param Offset <p>起始位置</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>长度</p> 
     * @return Limit <p>长度</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>长度</p>
     * @param Limit <p>长度</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeAccessCertsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAccessCertsRequest(DescribeAccessCertsRequest source) {
        if (source.CertDesc != null) {
            this.CertDesc = new String(source.CertDesc);
        }
        if (source.CertIds != null) {
            this.CertIds = new String[source.CertIds.length];
            for (int i = 0; i < source.CertIds.length; i++) {
                this.CertIds[i] = new String(source.CertIds[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CertDesc", this.CertDesc);
        this.setParamArraySimple(map, prefix + "CertIds.", this.CertIds);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

