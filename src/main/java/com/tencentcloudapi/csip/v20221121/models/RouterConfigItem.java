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

public class RouterConfigItem extends AbstractModel {

    /**
    * CKafka 接入方式
枚举值：
1：公网域名接入
2：支撑环境接入
4：VPC 内部路由接入
    */
    @SerializedName("AccessMethod")
    @Expose
    private Long AccessMethod;

    /**
    * 该接入方式对应的 CKafka 接入地址列表
    */
    @SerializedName("VipList")
    @Expose
    private VipConfigItem [] VipList;

    /**
     * Get CKafka 接入方式
枚举值：
1：公网域名接入
2：支撑环境接入
4：VPC 内部路由接入 
     * @return AccessMethod CKafka 接入方式
枚举值：
1：公网域名接入
2：支撑环境接入
4：VPC 内部路由接入
     */
    public Long getAccessMethod() {
        return this.AccessMethod;
    }

    /**
     * Set CKafka 接入方式
枚举值：
1：公网域名接入
2：支撑环境接入
4：VPC 内部路由接入
     * @param AccessMethod CKafka 接入方式
枚举值：
1：公网域名接入
2：支撑环境接入
4：VPC 内部路由接入
     */
    public void setAccessMethod(Long AccessMethod) {
        this.AccessMethod = AccessMethod;
    }

    /**
     * Get 该接入方式对应的 CKafka 接入地址列表 
     * @return VipList 该接入方式对应的 CKafka 接入地址列表
     */
    public VipConfigItem [] getVipList() {
        return this.VipList;
    }

    /**
     * Set 该接入方式对应的 CKafka 接入地址列表
     * @param VipList 该接入方式对应的 CKafka 接入地址列表
     */
    public void setVipList(VipConfigItem [] VipList) {
        this.VipList = VipList;
    }

    public RouterConfigItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RouterConfigItem(RouterConfigItem source) {
        if (source.AccessMethod != null) {
            this.AccessMethod = new Long(source.AccessMethod);
        }
        if (source.VipList != null) {
            this.VipList = new VipConfigItem[source.VipList.length];
            for (int i = 0; i < source.VipList.length; i++) {
                this.VipList[i] = new VipConfigItem(source.VipList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AccessMethod", this.AccessMethod);
        this.setParamArrayObj(map, prefix + "VipList.", this.VipList);

    }
}

