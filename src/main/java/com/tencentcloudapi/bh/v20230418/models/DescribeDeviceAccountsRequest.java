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

public class DescribeDeviceAccountsRequest extends AbstractModel {

    /**
    * <p>主机账号ID集合，非必需，如果使用IdSet则忽略其他过滤参数</p>
    */
    @SerializedName("IdSet")
    @Expose
    private Long [] IdSet;

    /**
    * <p>主机账号名</p><p>模糊查询，不能单独出现，必须与入参 DeviceId 一起提交</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>主机ID，未使用IdSet时必须携带</p>
    */
    @SerializedName("DeviceId")
    @Expose
    private Long DeviceId;

    /**
    * <p>分页偏移位置，默认值为0</p>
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
     * Get <p>主机账号ID集合，非必需，如果使用IdSet则忽略其他过滤参数</p> 
     * @return IdSet <p>主机账号ID集合，非必需，如果使用IdSet则忽略其他过滤参数</p>
     */
    public Long [] getIdSet() {
        return this.IdSet;
    }

    /**
     * Set <p>主机账号ID集合，非必需，如果使用IdSet则忽略其他过滤参数</p>
     * @param IdSet <p>主机账号ID集合，非必需，如果使用IdSet则忽略其他过滤参数</p>
     */
    public void setIdSet(Long [] IdSet) {
        this.IdSet = IdSet;
    }

    /**
     * Get <p>主机账号名</p><p>模糊查询，不能单独出现，必须与入参 DeviceId 一起提交</p> 
     * @return Account <p>主机账号名</p><p>模糊查询，不能单独出现，必须与入参 DeviceId 一起提交</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>主机账号名</p><p>模糊查询，不能单独出现，必须与入参 DeviceId 一起提交</p>
     * @param Account <p>主机账号名</p><p>模糊查询，不能单独出现，必须与入参 DeviceId 一起提交</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    /**
     * Get <p>主机ID，未使用IdSet时必须携带</p> 
     * @return DeviceId <p>主机ID，未使用IdSet时必须携带</p>
     */
    public Long getDeviceId() {
        return this.DeviceId;
    }

    /**
     * Set <p>主机ID，未使用IdSet时必须携带</p>
     * @param DeviceId <p>主机ID，未使用IdSet时必须携带</p>
     */
    public void setDeviceId(Long DeviceId) {
        this.DeviceId = DeviceId;
    }

    /**
     * Get <p>分页偏移位置，默认值为0</p> 
     * @return Offset <p>分页偏移位置，默认值为0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移位置，默认值为0</p>
     * @param Offset <p>分页偏移位置，默认值为0</p>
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

    public DescribeDeviceAccountsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDeviceAccountsRequest(DescribeDeviceAccountsRequest source) {
        if (source.IdSet != null) {
            this.IdSet = new Long[source.IdSet.length];
            for (int i = 0; i < source.IdSet.length; i++) {
                this.IdSet[i] = new Long(source.IdSet[i]);
            }
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.DeviceId != null) {
            this.DeviceId = new Long(source.DeviceId);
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
        this.setParamArraySimple(map, prefix + "IdSet.", this.IdSet);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "DeviceId", this.DeviceId);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

