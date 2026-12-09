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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeChangePwdTaskRequest extends AbstractModel {

    /**
    * <p>过滤数组。过滤数组。Name支持以下值: OperationId 任务ID TaskName 任务名</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>所属部门ID</p>
    */
    @SerializedName("DepartmentId")
    @Expose
    private String DepartmentId;

    /**
    * <p>分页偏移量，默认0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>每页条目数量，默认20</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>加密公钥</p><p>参数格式：SM2非压缩公钥</p><p>入参限制：130位HEX字符</p><p>传递此公钥时，会使用此公钥加密响应中的敏感信息，否则会使用默认加密策略加密。</p>
    */
    @SerializedName("ClientPublicKey")
    @Expose
    private String ClientPublicKey;

    /**
     * Get <p>过滤数组。过滤数组。Name支持以下值: OperationId 任务ID TaskName 任务名</p> 
     * @return Filters <p>过滤数组。过滤数组。Name支持以下值: OperationId 任务ID TaskName 任务名</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤数组。过滤数组。Name支持以下值: OperationId 任务ID TaskName 任务名</p>
     * @param Filters <p>过滤数组。过滤数组。Name支持以下值: OperationId 任务ID TaskName 任务名</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>所属部门ID</p> 
     * @return DepartmentId <p>所属部门ID</p>
     */
    public String getDepartmentId() {
        return this.DepartmentId;
    }

    /**
     * Set <p>所属部门ID</p>
     * @param DepartmentId <p>所属部门ID</p>
     */
    public void setDepartmentId(String DepartmentId) {
        this.DepartmentId = DepartmentId;
    }

    /**
     * Get <p>分页偏移量，默认0</p> 
     * @return Offset <p>分页偏移量，默认0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，默认0</p>
     * @param Offset <p>分页偏移量，默认0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>每页条目数量，默认20</p> 
     * @return Limit <p>每页条目数量，默认20</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页条目数量，默认20</p>
     * @param Limit <p>每页条目数量，默认20</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>加密公钥</p><p>参数格式：SM2非压缩公钥</p><p>入参限制：130位HEX字符</p><p>传递此公钥时，会使用此公钥加密响应中的敏感信息，否则会使用默认加密策略加密。</p> 
     * @return ClientPublicKey <p>加密公钥</p><p>参数格式：SM2非压缩公钥</p><p>入参限制：130位HEX字符</p><p>传递此公钥时，会使用此公钥加密响应中的敏感信息，否则会使用默认加密策略加密。</p>
     */
    public String getClientPublicKey() {
        return this.ClientPublicKey;
    }

    /**
     * Set <p>加密公钥</p><p>参数格式：SM2非压缩公钥</p><p>入参限制：130位HEX字符</p><p>传递此公钥时，会使用此公钥加密响应中的敏感信息，否则会使用默认加密策略加密。</p>
     * @param ClientPublicKey <p>加密公钥</p><p>参数格式：SM2非压缩公钥</p><p>入参限制：130位HEX字符</p><p>传递此公钥时，会使用此公钥加密响应中的敏感信息，否则会使用默认加密策略加密。</p>
     */
    public void setClientPublicKey(String ClientPublicKey) {
        this.ClientPublicKey = ClientPublicKey;
    }

    public DescribeChangePwdTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeChangePwdTaskRequest(DescribeChangePwdTaskRequest source) {
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.DepartmentId != null) {
            this.DepartmentId = new String(source.DepartmentId);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.ClientPublicKey != null) {
            this.ClientPublicKey = new String(source.ClientPublicKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "DepartmentId", this.DepartmentId);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "ClientPublicKey", this.ClientPublicKey);

    }
}

