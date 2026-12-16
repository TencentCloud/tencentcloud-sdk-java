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

public class CurveResource extends AbstractModel {

    /**
    * <p>资源id</p>
    */
    @SerializedName("ResourceID")
    @Expose
    private String ResourceID;

    /**
    * <p>子资源id</p>
    */
    @SerializedName("SubresourceID")
    @Expose
    private String SubresourceID;

    /**
     * Get <p>资源id</p> 
     * @return ResourceID <p>资源id</p>
     */
    public String getResourceID() {
        return this.ResourceID;
    }

    /**
     * Set <p>资源id</p>
     * @param ResourceID <p>资源id</p>
     */
    public void setResourceID(String ResourceID) {
        this.ResourceID = ResourceID;
    }

    /**
     * Get <p>子资源id</p> 
     * @return SubresourceID <p>子资源id</p>
     */
    public String getSubresourceID() {
        return this.SubresourceID;
    }

    /**
     * Set <p>子资源id</p>
     * @param SubresourceID <p>子资源id</p>
     */
    public void setSubresourceID(String SubresourceID) {
        this.SubresourceID = SubresourceID;
    }

    public CurveResource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CurveResource(CurveResource source) {
        if (source.ResourceID != null) {
            this.ResourceID = new String(source.ResourceID);
        }
        if (source.SubresourceID != null) {
            this.SubresourceID = new String(source.SubresourceID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceID", this.ResourceID);
        this.setParamSimple(map, prefix + "SubresourceID", this.SubresourceID);

    }
}

