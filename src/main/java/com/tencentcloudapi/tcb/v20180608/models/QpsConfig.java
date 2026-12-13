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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QpsConfig extends AbstractModel {

    /**
    * 
    */
    @SerializedName("QpsQuota")
    @Expose
    private Long QpsQuota;

    /**
    * 
    */
    @SerializedName("QpsCustomLimit")
    @Expose
    private Long QpsCustomLimit;

    /**
     * Get  
     * @return QpsQuota 
     */
    public Long getQpsQuota() {
        return this.QpsQuota;
    }

    /**
     * Set 
     * @param QpsQuota 
     */
    public void setQpsQuota(Long QpsQuota) {
        this.QpsQuota = QpsQuota;
    }

    /**
     * Get  
     * @return QpsCustomLimit 
     */
    public Long getQpsCustomLimit() {
        return this.QpsCustomLimit;
    }

    /**
     * Set 
     * @param QpsCustomLimit 
     */
    public void setQpsCustomLimit(Long QpsCustomLimit) {
        this.QpsCustomLimit = QpsCustomLimit;
    }

    public QpsConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QpsConfig(QpsConfig source) {
        if (source.QpsQuota != null) {
            this.QpsQuota = new Long(source.QpsQuota);
        }
        if (source.QpsCustomLimit != null) {
            this.QpsCustomLimit = new Long(source.QpsCustomLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QpsQuota", this.QpsQuota);
        this.setParamSimple(map, prefix + "QpsCustomLimit", this.QpsCustomLimit);

    }
}

