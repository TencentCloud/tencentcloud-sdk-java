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

public class PGConfig extends AbstractModel {

    /**
    * <p>规格</p><ul><li>pg.it.micro1：0.5核 1 GiB，磁盘 20～16000 GB </li><li>pg.it.small2：1 核 2 GiB，磁盘 20～32000 GB </li><li>pg.it.medium4：2 核 4 GiB，磁盘 20～32000 GB </li><li>pg.it.medium6：2 核 6 GiB，磁盘 20～32000 GB </li><li>pg.it.large8：4 核 8 GiB，磁盘 20～32000 GB </li><li>pg.it.2xlarge16：8 核 16 GiB，磁盘 20～32000 GB </li><li>pg.it.4xlarge32：16 核 32 GiB，磁盘 20～32000 GB </li><li>pg.it.8xlarge64：32 核 64 GiB，磁盘 20～32000 GB</li></ul>
    */
    @SerializedName("PGSpec")
    @Expose
    private String PGSpec;

    /**
    * <p>磁盘大小；取值必须大于或等于20且为10的倍数。</p><p>单位：GB</p>
    */
    @SerializedName("PGStorage")
    @Expose
    private Long PGStorage;

    /**
    * <p>实例类型（微型/标准）</p><ul><li>SHARED：微型</li><li>DEDICATED：标准</li><li>仅满足要求的套餐支持标准pg；仅有标准pg支持指定pg参数（如规格、磁盘）</li></ul>
    */
    @SerializedName("TenantType")
    @Expose
    private String TenantType;

    /**
     * Get <p>规格</p><ul><li>pg.it.micro1：0.5核 1 GiB，磁盘 20～16000 GB </li><li>pg.it.small2：1 核 2 GiB，磁盘 20～32000 GB </li><li>pg.it.medium4：2 核 4 GiB，磁盘 20～32000 GB </li><li>pg.it.medium6：2 核 6 GiB，磁盘 20～32000 GB </li><li>pg.it.large8：4 核 8 GiB，磁盘 20～32000 GB </li><li>pg.it.2xlarge16：8 核 16 GiB，磁盘 20～32000 GB </li><li>pg.it.4xlarge32：16 核 32 GiB，磁盘 20～32000 GB </li><li>pg.it.8xlarge64：32 核 64 GiB，磁盘 20～32000 GB</li></ul> 
     * @return PGSpec <p>规格</p><ul><li>pg.it.micro1：0.5核 1 GiB，磁盘 20～16000 GB </li><li>pg.it.small2：1 核 2 GiB，磁盘 20～32000 GB </li><li>pg.it.medium4：2 核 4 GiB，磁盘 20～32000 GB </li><li>pg.it.medium6：2 核 6 GiB，磁盘 20～32000 GB </li><li>pg.it.large8：4 核 8 GiB，磁盘 20～32000 GB </li><li>pg.it.2xlarge16：8 核 16 GiB，磁盘 20～32000 GB </li><li>pg.it.4xlarge32：16 核 32 GiB，磁盘 20～32000 GB </li><li>pg.it.8xlarge64：32 核 64 GiB，磁盘 20～32000 GB</li></ul>
     */
    public String getPGSpec() {
        return this.PGSpec;
    }

    /**
     * Set <p>规格</p><ul><li>pg.it.micro1：0.5核 1 GiB，磁盘 20～16000 GB </li><li>pg.it.small2：1 核 2 GiB，磁盘 20～32000 GB </li><li>pg.it.medium4：2 核 4 GiB，磁盘 20～32000 GB </li><li>pg.it.medium6：2 核 6 GiB，磁盘 20～32000 GB </li><li>pg.it.large8：4 核 8 GiB，磁盘 20～32000 GB </li><li>pg.it.2xlarge16：8 核 16 GiB，磁盘 20～32000 GB </li><li>pg.it.4xlarge32：16 核 32 GiB，磁盘 20～32000 GB </li><li>pg.it.8xlarge64：32 核 64 GiB，磁盘 20～32000 GB</li></ul>
     * @param PGSpec <p>规格</p><ul><li>pg.it.micro1：0.5核 1 GiB，磁盘 20～16000 GB </li><li>pg.it.small2：1 核 2 GiB，磁盘 20～32000 GB </li><li>pg.it.medium4：2 核 4 GiB，磁盘 20～32000 GB </li><li>pg.it.medium6：2 核 6 GiB，磁盘 20～32000 GB </li><li>pg.it.large8：4 核 8 GiB，磁盘 20～32000 GB </li><li>pg.it.2xlarge16：8 核 16 GiB，磁盘 20～32000 GB </li><li>pg.it.4xlarge32：16 核 32 GiB，磁盘 20～32000 GB </li><li>pg.it.8xlarge64：32 核 64 GiB，磁盘 20～32000 GB</li></ul>
     */
    public void setPGSpec(String PGSpec) {
        this.PGSpec = PGSpec;
    }

    /**
     * Get <p>磁盘大小；取值必须大于或等于20且为10的倍数。</p><p>单位：GB</p> 
     * @return PGStorage <p>磁盘大小；取值必须大于或等于20且为10的倍数。</p><p>单位：GB</p>
     */
    public Long getPGStorage() {
        return this.PGStorage;
    }

    /**
     * Set <p>磁盘大小；取值必须大于或等于20且为10的倍数。</p><p>单位：GB</p>
     * @param PGStorage <p>磁盘大小；取值必须大于或等于20且为10的倍数。</p><p>单位：GB</p>
     */
    public void setPGStorage(Long PGStorage) {
        this.PGStorage = PGStorage;
    }

    /**
     * Get <p>实例类型（微型/标准）</p><ul><li>SHARED：微型</li><li>DEDICATED：标准</li><li>仅满足要求的套餐支持标准pg；仅有标准pg支持指定pg参数（如规格、磁盘）</li></ul> 
     * @return TenantType <p>实例类型（微型/标准）</p><ul><li>SHARED：微型</li><li>DEDICATED：标准</li><li>仅满足要求的套餐支持标准pg；仅有标准pg支持指定pg参数（如规格、磁盘）</li></ul>
     */
    public String getTenantType() {
        return this.TenantType;
    }

    /**
     * Set <p>实例类型（微型/标准）</p><ul><li>SHARED：微型</li><li>DEDICATED：标准</li><li>仅满足要求的套餐支持标准pg；仅有标准pg支持指定pg参数（如规格、磁盘）</li></ul>
     * @param TenantType <p>实例类型（微型/标准）</p><ul><li>SHARED：微型</li><li>DEDICATED：标准</li><li>仅满足要求的套餐支持标准pg；仅有标准pg支持指定pg参数（如规格、磁盘）</li></ul>
     */
    public void setTenantType(String TenantType) {
        this.TenantType = TenantType;
    }

    public PGConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PGConfig(PGConfig source) {
        if (source.PGSpec != null) {
            this.PGSpec = new String(source.PGSpec);
        }
        if (source.PGStorage != null) {
            this.PGStorage = new Long(source.PGStorage);
        }
        if (source.TenantType != null) {
            this.TenantType = new String(source.TenantType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PGSpec", this.PGSpec);
        this.setParamSimple(map, prefix + "PGStorage", this.PGStorage);
        this.setParamSimple(map, prefix + "TenantType", this.TenantType);

    }
}

