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

public class OrganizationLogAccessFilterItem extends AbstractModel {

    /**
    * <p>过滤字段。多个过滤条件之间为 AND。Common 在 Uin、NickName、MemberId 之间为 OR</p>
枚举值：
Common：同时搜索 Uin、NickName、MemberId
Uin：主账号 UIN
NickName：账号昵称
MemberId：成员 ID
AppId：AppId
NodeName：部门名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>过滤值</p>
    */
    @SerializedName("Values")
    @Expose
    private String [] Values;

    /**
    * <p>比较方式</p>
枚举值：
1：等于
6：不等于
7：在列表中
8：不在列表中
9：模糊匹配
13：非模糊匹配
    */
    @SerializedName("OperatorType")
    @Expose
    private Long OperatorType;

    /**
     * Get <p>过滤字段。多个过滤条件之间为 AND。Common 在 Uin、NickName、MemberId 之间为 OR</p>
枚举值：
Common：同时搜索 Uin、NickName、MemberId
Uin：主账号 UIN
NickName：账号昵称
MemberId：成员 ID
AppId：AppId
NodeName：部门名称 
     * @return Name <p>过滤字段。多个过滤条件之间为 AND。Common 在 Uin、NickName、MemberId 之间为 OR</p>
枚举值：
Common：同时搜索 Uin、NickName、MemberId
Uin：主账号 UIN
NickName：账号昵称
MemberId：成员 ID
AppId：AppId
NodeName：部门名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>过滤字段。多个过滤条件之间为 AND。Common 在 Uin、NickName、MemberId 之间为 OR</p>
枚举值：
Common：同时搜索 Uin、NickName、MemberId
Uin：主账号 UIN
NickName：账号昵称
MemberId：成员 ID
AppId：AppId
NodeName：部门名称
     * @param Name <p>过滤字段。多个过滤条件之间为 AND。Common 在 Uin、NickName、MemberId 之间为 OR</p>
枚举值：
Common：同时搜索 Uin、NickName、MemberId
Uin：主账号 UIN
NickName：账号昵称
MemberId：成员 ID
AppId：AppId
NodeName：部门名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>过滤值</p> 
     * @return Values <p>过滤值</p>
     */
    public String [] getValues() {
        return this.Values;
    }

    /**
     * Set <p>过滤值</p>
     * @param Values <p>过滤值</p>
     */
    public void setValues(String [] Values) {
        this.Values = Values;
    }

    /**
     * Get <p>比较方式</p>
枚举值：
1：等于
6：不等于
7：在列表中
8：不在列表中
9：模糊匹配
13：非模糊匹配 
     * @return OperatorType <p>比较方式</p>
枚举值：
1：等于
6：不等于
7：在列表中
8：不在列表中
9：模糊匹配
13：非模糊匹配
     */
    public Long getOperatorType() {
        return this.OperatorType;
    }

    /**
     * Set <p>比较方式</p>
枚举值：
1：等于
6：不等于
7：在列表中
8：不在列表中
9：模糊匹配
13：非模糊匹配
     * @param OperatorType <p>比较方式</p>
枚举值：
1：等于
6：不等于
7：在列表中
8：不在列表中
9：模糊匹配
13：非模糊匹配
     */
    public void setOperatorType(Long OperatorType) {
        this.OperatorType = OperatorType;
    }

    public OrganizationLogAccessFilterItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OrganizationLogAccessFilterItem(OrganizationLogAccessFilterItem source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Values != null) {
            this.Values = new String[source.Values.length];
            for (int i = 0; i < source.Values.length; i++) {
                this.Values[i] = new String(source.Values[i]);
            }
        }
        if (source.OperatorType != null) {
            this.OperatorType = new Long(source.OperatorType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Values.", this.Values);
        this.setParamSimple(map, prefix + "OperatorType", this.OperatorType);

    }
}

