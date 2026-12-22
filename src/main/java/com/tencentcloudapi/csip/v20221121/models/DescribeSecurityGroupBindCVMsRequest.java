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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSecurityGroupBindCVMsRequest extends AbstractModel {

    /**
    * <p>安全组ID<br>参数格式：形如 sg-xxxxxxxx<br>入参限制：不能为空，且长度不超过64个字符<br>取值参考：通过资产中心的安全组资产列表获取</p>
    */
    @SerializedName("SecurityGroupID")
    @Expose
    private String SecurityGroupID;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>安全组ID<br>参数格式：形如 sg-xxxxxxxx<br>入参限制：不能为空，且长度不超过64个字符<br>取值参考：通过资产中心的安全组资产列表获取</p> 
     * @return SecurityGroupID <p>安全组ID<br>参数格式：形如 sg-xxxxxxxx<br>入参限制：不能为空，且长度不超过64个字符<br>取值参考：通过资产中心的安全组资产列表获取</p>
     */
    public String getSecurityGroupID() {
        return this.SecurityGroupID;
    }

    /**
     * Set <p>安全组ID<br>参数格式：形如 sg-xxxxxxxx<br>入参限制：不能为空，且长度不超过64个字符<br>取值参考：通过资产中心的安全组资产列表获取</p>
     * @param SecurityGroupID <p>安全组ID<br>参数格式：形如 sg-xxxxxxxx<br>入参限制：不能为空，且长度不超过64个字符<br>取值参考：通过资产中心的安全组资产列表获取</p>
     */
    public void setSecurityGroupID(String SecurityGroupID) {
        this.SecurityGroupID = SecurityGroupID;
    }

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    public DescribeSecurityGroupBindCVMsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSecurityGroupBindCVMsRequest(DescribeSecurityGroupBindCVMsRequest source) {
        if (source.SecurityGroupID != null) {
            this.SecurityGroupID = new String(source.SecurityGroupID);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecurityGroupID", this.SecurityGroupID);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

