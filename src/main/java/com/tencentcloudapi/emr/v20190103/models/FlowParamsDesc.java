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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class FlowParamsDesc extends AbstractModel {

    /**
    * <p>参数key</p>
    */
    @SerializedName("PKey")
    @Expose
    private String PKey;

    /**
    * <p>参数value</p>
    */
    @SerializedName("PValue")
    @Expose
    private String PValue;

    /**
    * <p>提示信息</p>
    */
    @SerializedName("Tips")
    @Expose
    private String Tips;

    /**
     * Get <p>参数key</p> 
     * @return PKey <p>参数key</p>
     */
    public String getPKey() {
        return this.PKey;
    }

    /**
     * Set <p>参数key</p>
     * @param PKey <p>参数key</p>
     */
    public void setPKey(String PKey) {
        this.PKey = PKey;
    }

    /**
     * Get <p>参数value</p> 
     * @return PValue <p>参数value</p>
     */
    public String getPValue() {
        return this.PValue;
    }

    /**
     * Set <p>参数value</p>
     * @param PValue <p>参数value</p>
     */
    public void setPValue(String PValue) {
        this.PValue = PValue;
    }

    /**
     * Get <p>提示信息</p> 
     * @return Tips <p>提示信息</p>
     */
    public String getTips() {
        return this.Tips;
    }

    /**
     * Set <p>提示信息</p>
     * @param Tips <p>提示信息</p>
     */
    public void setTips(String Tips) {
        this.Tips = Tips;
    }

    public FlowParamsDesc() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FlowParamsDesc(FlowParamsDesc source) {
        if (source.PKey != null) {
            this.PKey = new String(source.PKey);
        }
        if (source.PValue != null) {
            this.PValue = new String(source.PValue);
        }
        if (source.Tips != null) {
            this.Tips = new String(source.Tips);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PKey", this.PKey);
        this.setParamSimple(map, prefix + "PValue", this.PValue);
        this.setParamSimple(map, prefix + "Tips", this.Tips);

    }
}

