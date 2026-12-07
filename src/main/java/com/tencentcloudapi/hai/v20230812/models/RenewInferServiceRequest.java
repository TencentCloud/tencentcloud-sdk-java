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
package com.tencentcloudapi.hai.v20230812.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RenewInferServiceRequest extends AbstractModel {

    /**
    * <p>服务ID</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>包年包月续费参数</p>
    */
    @SerializedName("ServiceChargePrepaid")
    @Expose
    private ServiceChargePrepaid ServiceChargePrepaid;

    /**
     * Get <p>服务ID</p> 
     * @return ServiceId <p>服务ID</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>服务ID</p>
     * @param ServiceId <p>服务ID</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>包年包月续费参数</p> 
     * @return ServiceChargePrepaid <p>包年包月续费参数</p>
     */
    public ServiceChargePrepaid getServiceChargePrepaid() {
        return this.ServiceChargePrepaid;
    }

    /**
     * Set <p>包年包月续费参数</p>
     * @param ServiceChargePrepaid <p>包年包月续费参数</p>
     */
    public void setServiceChargePrepaid(ServiceChargePrepaid ServiceChargePrepaid) {
        this.ServiceChargePrepaid = ServiceChargePrepaid;
    }

    public RenewInferServiceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RenewInferServiceRequest(RenewInferServiceRequest source) {
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.ServiceChargePrepaid != null) {
            this.ServiceChargePrepaid = new ServiceChargePrepaid(source.ServiceChargePrepaid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamObj(map, prefix + "ServiceChargePrepaid.", this.ServiceChargePrepaid);

    }
}

