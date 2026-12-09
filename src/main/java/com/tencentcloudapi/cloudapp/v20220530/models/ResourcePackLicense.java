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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ResourcePackLicense extends AbstractModel {

    /**
    * <p>licenseID</p>
    */
    @SerializedName("LicenseId")
    @Expose
    private String LicenseId;

    /**
    * <p>激活时间</p>
    */
    @SerializedName("ActivationDate")
    @Expose
    private String ActivationDate;

    /**
    * <p>过期时间</p>
    */
    @SerializedName("ExpirationDate")
    @Expose
    private String ExpirationDate;

    /**
    * <p>license状态</p><p>枚举值：</p><ul><li>Active： 已激活</li><li>Expired： 已过期</li><li>Isolated： 已隔离</li><li>Destroyed： 已销毁</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>license规格</p>
    */
    @SerializedName("AuthorizedSpecification")
    @Expose
    private SaleParam [] AuthorizedSpecification;

    /**
    * <p>资源ID</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get <p>licenseID</p> 
     * @return LicenseId <p>licenseID</p>
     */
    public String getLicenseId() {
        return this.LicenseId;
    }

    /**
     * Set <p>licenseID</p>
     * @param LicenseId <p>licenseID</p>
     */
    public void setLicenseId(String LicenseId) {
        this.LicenseId = LicenseId;
    }

    /**
     * Get <p>激活时间</p> 
     * @return ActivationDate <p>激活时间</p>
     */
    public String getActivationDate() {
        return this.ActivationDate;
    }

    /**
     * Set <p>激活时间</p>
     * @param ActivationDate <p>激活时间</p>
     */
    public void setActivationDate(String ActivationDate) {
        this.ActivationDate = ActivationDate;
    }

    /**
     * Get <p>过期时间</p> 
     * @return ExpirationDate <p>过期时间</p>
     */
    public String getExpirationDate() {
        return this.ExpirationDate;
    }

    /**
     * Set <p>过期时间</p>
     * @param ExpirationDate <p>过期时间</p>
     */
    public void setExpirationDate(String ExpirationDate) {
        this.ExpirationDate = ExpirationDate;
    }

    /**
     * Get <p>license状态</p><p>枚举值：</p><ul><li>Active： 已激活</li><li>Expired： 已过期</li><li>Isolated： 已隔离</li><li>Destroyed： 已销毁</li></ul> 
     * @return Status <p>license状态</p><p>枚举值：</p><ul><li>Active： 已激活</li><li>Expired： 已过期</li><li>Isolated： 已隔离</li><li>Destroyed： 已销毁</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>license状态</p><p>枚举值：</p><ul><li>Active： 已激活</li><li>Expired： 已过期</li><li>Isolated： 已隔离</li><li>Destroyed： 已销毁</li></ul>
     * @param Status <p>license状态</p><p>枚举值：</p><ul><li>Active： 已激活</li><li>Expired： 已过期</li><li>Isolated： 已隔离</li><li>Destroyed： 已销毁</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>license规格</p> 
     * @return AuthorizedSpecification <p>license规格</p>
     */
    public SaleParam [] getAuthorizedSpecification() {
        return this.AuthorizedSpecification;
    }

    /**
     * Set <p>license规格</p>
     * @param AuthorizedSpecification <p>license规格</p>
     */
    public void setAuthorizedSpecification(SaleParam [] AuthorizedSpecification) {
        this.AuthorizedSpecification = AuthorizedSpecification;
    }

    /**
     * Get <p>资源ID</p> 
     * @return ResourceId <p>资源ID</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源ID</p>
     * @param ResourceId <p>资源ID</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public ResourcePackLicense() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourcePackLicense(ResourcePackLicense source) {
        if (source.LicenseId != null) {
            this.LicenseId = new String(source.LicenseId);
        }
        if (source.ActivationDate != null) {
            this.ActivationDate = new String(source.ActivationDate);
        }
        if (source.ExpirationDate != null) {
            this.ExpirationDate = new String(source.ExpirationDate);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.AuthorizedSpecification != null) {
            this.AuthorizedSpecification = new SaleParam[source.AuthorizedSpecification.length];
            for (int i = 0; i < source.AuthorizedSpecification.length; i++) {
                this.AuthorizedSpecification[i] = new SaleParam(source.AuthorizedSpecification[i]);
            }
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LicenseId", this.LicenseId);
        this.setParamSimple(map, prefix + "ActivationDate", this.ActivationDate);
        this.setParamSimple(map, prefix + "ExpirationDate", this.ExpirationDate);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "AuthorizedSpecification.", this.AuthorizedSpecification);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

