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

public class LogAnalysisStorageLanguageEntry extends AbstractModel {

    /**
    * <p>产品编码</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>日志保存的语言 zh/en</p>
    */
    @SerializedName("Language")
    @Expose
    private String Language;

    /**
    * <p>成员AppId</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
     * Get <p>产品编码</p> 
     * @return Product <p>产品编码</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品编码</p>
     * @param Product <p>产品编码</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>日志保存的语言 zh/en</p> 
     * @return Language <p>日志保存的语言 zh/en</p>
     */
    public String getLanguage() {
        return this.Language;
    }

    /**
     * Set <p>日志保存的语言 zh/en</p>
     * @param Language <p>日志保存的语言 zh/en</p>
     */
    public void setLanguage(String Language) {
        this.Language = Language;
    }

    /**
     * Get <p>成员AppId</p> 
     * @return AppId <p>成员AppId</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>成员AppId</p>
     * @param AppId <p>成员AppId</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    public LogAnalysisStorageLanguageEntry() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisStorageLanguageEntry(LogAnalysisStorageLanguageEntry source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.Language != null) {
            this.Language = new String(source.Language);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "Language", this.Language);
        this.setParamSimple(map, prefix + "AppId", this.AppId);

    }
}

