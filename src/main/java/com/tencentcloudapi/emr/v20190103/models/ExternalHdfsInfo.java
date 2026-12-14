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

public class ExternalHdfsInfo extends AbstractModel {

    /**
    * <p>是否依赖外部</p>
    */
    @SerializedName("Depend")
    @Expose
    private Boolean Depend;

    /**
    * <p>namenode服务id</p>
    */
    @SerializedName("NameService")
    @Expose
    private String NameService;

    /**
    * <p>namenode地址</p>
    */
    @SerializedName("NameNodes")
    @Expose
    private ExternalHdfsNameNode [] NameNodes;

    /**
     * Get <p>是否依赖外部</p> 
     * @return Depend <p>是否依赖外部</p>
     */
    public Boolean getDepend() {
        return this.Depend;
    }

    /**
     * Set <p>是否依赖外部</p>
     * @param Depend <p>是否依赖外部</p>
     */
    public void setDepend(Boolean Depend) {
        this.Depend = Depend;
    }

    /**
     * Get <p>namenode服务id</p> 
     * @return NameService <p>namenode服务id</p>
     */
    public String getNameService() {
        return this.NameService;
    }

    /**
     * Set <p>namenode服务id</p>
     * @param NameService <p>namenode服务id</p>
     */
    public void setNameService(String NameService) {
        this.NameService = NameService;
    }

    /**
     * Get <p>namenode地址</p> 
     * @return NameNodes <p>namenode地址</p>
     */
    public ExternalHdfsNameNode [] getNameNodes() {
        return this.NameNodes;
    }

    /**
     * Set <p>namenode地址</p>
     * @param NameNodes <p>namenode地址</p>
     */
    public void setNameNodes(ExternalHdfsNameNode [] NameNodes) {
        this.NameNodes = NameNodes;
    }

    public ExternalHdfsInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExternalHdfsInfo(ExternalHdfsInfo source) {
        if (source.Depend != null) {
            this.Depend = new Boolean(source.Depend);
        }
        if (source.NameService != null) {
            this.NameService = new String(source.NameService);
        }
        if (source.NameNodes != null) {
            this.NameNodes = new ExternalHdfsNameNode[source.NameNodes.length];
            for (int i = 0; i < source.NameNodes.length; i++) {
                this.NameNodes[i] = new ExternalHdfsNameNode(source.NameNodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Depend", this.Depend);
        this.setParamSimple(map, prefix + "NameService", this.NameService);
        this.setParamArrayObj(map, prefix + "NameNodes.", this.NameNodes);

    }
}

