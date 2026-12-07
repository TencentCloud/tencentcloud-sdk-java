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
package com.tencentcloudapi.cvm.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImportChcHostsRequest extends AbstractModel {

    /**
    * <p>待导入的服务器信息</p><p>批量导入最多 100 台设备</p>
    */
    @SerializedName("ChcHosts")
    @Expose
    private ImportChcHost [] ChcHosts;

    /**
     * Get <p>待导入的服务器信息</p><p>批量导入最多 100 台设备</p> 
     * @return ChcHosts <p>待导入的服务器信息</p><p>批量导入最多 100 台设备</p>
     */
    public ImportChcHost [] getChcHosts() {
        return this.ChcHosts;
    }

    /**
     * Set <p>待导入的服务器信息</p><p>批量导入最多 100 台设备</p>
     * @param ChcHosts <p>待导入的服务器信息</p><p>批量导入最多 100 台设备</p>
     */
    public void setChcHosts(ImportChcHost [] ChcHosts) {
        this.ChcHosts = ChcHosts;
    }

    public ImportChcHostsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImportChcHostsRequest(ImportChcHostsRequest source) {
        if (source.ChcHosts != null) {
            this.ChcHosts = new ImportChcHost[source.ChcHosts.length];
            for (int i = 0; i < source.ChcHosts.length; i++) {
                this.ChcHosts[i] = new ImportChcHost(source.ChcHosts[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ChcHosts.", this.ChcHosts);

    }
}

