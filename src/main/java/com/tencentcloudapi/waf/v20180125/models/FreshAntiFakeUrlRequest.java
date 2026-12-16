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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class FreshAntiFakeUrlRequest extends AbstractModel {

    /**
    * 域名
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * 防篡改配置记录 ID，可通过查询防篡改规则列表接口（DescribeAntiFakeRules）获取或在控制台查看
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
     * Get 域名 
     * @return Domain 域名
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set 域名
     * @param Domain 域名
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get 防篡改配置记录 ID，可通过查询防篡改规则列表接口（DescribeAntiFakeRules）获取或在控制台查看 
     * @return Id 防篡改配置记录 ID，可通过查询防篡改规则列表接口（DescribeAntiFakeRules）获取或在控制台查看
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set 防篡改配置记录 ID，可通过查询防篡改规则列表接口（DescribeAntiFakeRules）获取或在控制台查看
     * @param Id 防篡改配置记录 ID，可通过查询防篡改规则列表接口（DescribeAntiFakeRules）获取或在控制台查看
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    public FreshAntiFakeUrlRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FreshAntiFakeUrlRequest(FreshAntiFakeUrlRequest source) {
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "Id", this.Id);

    }
}

