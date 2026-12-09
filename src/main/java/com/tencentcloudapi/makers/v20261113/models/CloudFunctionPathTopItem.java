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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloudFunctionPathTopItem extends AbstractModel {

    /**
    * <p>请求路径</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Calls")
    @Expose
    private Long Calls;

    /**
     * Get <p>请求路径</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Path <p>请求路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>请求路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Path <p>请求路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Calls <p>调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCalls() {
        return this.Calls;
    }

    /**
     * Set <p>调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Calls <p>调用次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCalls(Long Calls) {
        this.Calls = Calls;
    }

    public CloudFunctionPathTopItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionPathTopItem(CloudFunctionPathTopItem source) {
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Calls != null) {
            this.Calls = new Long(source.Calls);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Calls", this.Calls);

    }
}

