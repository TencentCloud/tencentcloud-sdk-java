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

public class ExternalHdfsNameNode extends AbstractModel {

    /**
    * <p>namenode名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>rpc地址</p>
    */
    @SerializedName("RpcAddress")
    @Expose
    private String RpcAddress;

    /**
    * <p>http地址</p>
    */
    @SerializedName("HttpAddress")
    @Expose
    private String HttpAddress;

    /**
     * Get <p>namenode名称</p> 
     * @return Name <p>namenode名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>namenode名称</p>
     * @param Name <p>namenode名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>rpc地址</p> 
     * @return RpcAddress <p>rpc地址</p>
     */
    public String getRpcAddress() {
        return this.RpcAddress;
    }

    /**
     * Set <p>rpc地址</p>
     * @param RpcAddress <p>rpc地址</p>
     */
    public void setRpcAddress(String RpcAddress) {
        this.RpcAddress = RpcAddress;
    }

    /**
     * Get <p>http地址</p> 
     * @return HttpAddress <p>http地址</p>
     */
    public String getHttpAddress() {
        return this.HttpAddress;
    }

    /**
     * Set <p>http地址</p>
     * @param HttpAddress <p>http地址</p>
     */
    public void setHttpAddress(String HttpAddress) {
        this.HttpAddress = HttpAddress;
    }

    public ExternalHdfsNameNode() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExternalHdfsNameNode(ExternalHdfsNameNode source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.RpcAddress != null) {
            this.RpcAddress = new String(source.RpcAddress);
        }
        if (source.HttpAddress != null) {
            this.HttpAddress = new String(source.HttpAddress);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "RpcAddress", this.RpcAddress);
        this.setParamSimple(map, prefix + "HttpAddress", this.HttpAddress);

    }
}

