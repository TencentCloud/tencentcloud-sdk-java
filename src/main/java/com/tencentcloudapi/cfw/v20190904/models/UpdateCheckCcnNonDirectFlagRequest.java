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
package com.tencentcloudapi.cfw.v20190904.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateCheckCcnNonDirectFlagRequest extends AbstractModel {

    /**
    * <p>云联网实例ID，可通过云联网 DescribeCcns 接口查询获取，或在云联网控制台查看</p>
    */
    @SerializedName("CcnId")
    @Expose
    private String CcnId;

    /**
     * Get <p>云联网实例ID，可通过云联网 DescribeCcns 接口查询获取，或在云联网控制台查看</p> 
     * @return CcnId <p>云联网实例ID，可通过云联网 DescribeCcns 接口查询获取，或在云联网控制台查看</p>
     */
    public String getCcnId() {
        return this.CcnId;
    }

    /**
     * Set <p>云联网实例ID，可通过云联网 DescribeCcns 接口查询获取，或在云联网控制台查看</p>
     * @param CcnId <p>云联网实例ID，可通过云联网 DescribeCcns 接口查询获取，或在云联网控制台查看</p>
     */
    public void setCcnId(String CcnId) {
        this.CcnId = CcnId;
    }

    public UpdateCheckCcnNonDirectFlagRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateCheckCcnNonDirectFlagRequest(UpdateCheckCcnNonDirectFlagRequest source) {
        if (source.CcnId != null) {
            this.CcnId = new String(source.CcnId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CcnId", this.CcnId);

    }
}

